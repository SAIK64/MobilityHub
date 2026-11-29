package projet.saik;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:saik-session-test;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        // Les variables d'environnement SAIK_* de la machine ne doivent pas changer le résultat des tests.
        "saik.iris-demo-password=",
        "saik.admin.email=",
        "saik.admin.password=",
        "saik.legacy-demo-password="
})
@AutoConfigureMockMvc
// Vérifie que les sessions ne se mélangent pas entre comptes et ne survivent pas à un redémarrage.
class SessionSecurityTests {
    private static final String PASSWORD = "password-session-test";

    @Autowired MockMvc mvc;
    // Doit rester à false : sinon DevTools réactive les sessions persistantes entre redémarrages.
    @Value("${server.servlet.session.persistent}") boolean persistentSessions;

    @Test
    // Les sessions ne sont pas conservées d'un redémarrage à l'autre.
    void sessionsAreNotPersistedAcrossRestarts() {
        assertFalse(persistentSessions);
    }

    @Test
    // Chaque session ne voit que son propre compte, et une déconnexion termine bien la session.
    void sessionsNeverMixAccounts() throws Exception {
        register("session-a@example.test");
        register("session-b@example.test");
        MockHttpSession sessionA = formLogin("session-a@example.test");
        MockHttpSession sessionB = formLogin("session-b@example.test");

        mvc.perform(get("/api/profile").session(sessionA))
                .andExpect(status().isOk()).andExpect(jsonPath("$.email").value("session-a@example.test"));
        mvc.perform(get("/api/profile").session(sessionB))
                .andExpect(status().isOk()).andExpect(jsonPath("$.email").value("session-b@example.test"));

        // Après la déconnexion de A, sa session est refusée alors que celle de B reste valide.
        mvc.perform(post("/logout").with(csrf()).session(sessionA)).andExpect(status().is3xxRedirection());
        mvc.perform(get("/api/profile").session(sessionA)).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/profile").session(sessionB))
                .andExpect(status().isOk()).andExpect(jsonPath("$.email").value("session-b@example.test"));
    }

    @Test
    // Les pages d'un compte connecté ne doivent jamais être gardées dans le cache du navigateur.
    void authenticatedPagesAreNotCacheable() throws Exception {
        register("cache@example.test");
        MockHttpSession session = formLogin("cache@example.test");
        mvc.perform(get("/dashboard").session(session)).andExpect(status().isOk())
                .andExpect(header().string("Cache-Control", org.hamcrest.Matchers.containsString("no-store")));
        mvc.perform(get("/api/profile").session(session)).andExpect(status().isOk())
                .andExpect(header().string("Cache-Control", org.hamcrest.Matchers.containsString("no-store")));
    }

    private void register(String email) throws Exception {
        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON)
                .content("{\"firstName\":\"Test\",\"lastName\":\"User\","
                        + "\"email\":\"" + email + "\",\"password\":\"" + PASSWORD + "\"}"))
                .andExpect(status().isCreated());
    }

    private MockHttpSession formLogin(String email) throws Exception {
        var result = mvc.perform(post("/login").with(csrf()).param("username", email).param("password", PASSWORD))
                .andExpect(status().is3xxRedirection()).andReturn();
        return (MockHttpSession) result.getRequest().getSession(false);
    }
}
