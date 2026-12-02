package projet.saik.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import projet.saik.model.User;
import projet.saik.service.AccountService;
import projet.saik.dto.UserRegisterDTO;
import projet.saik.dto.UserResponseDTO;
import projet.saik.dto.UserUpdateDTO;

@RestController
// Le contrôleur REST pour la gestion des utilisateurs, accessible via ce choix de URL /api/v1/admin/users pour eviter les conflits avec d’autres contrôleurs sur le navigateur
@RequestMapping("/api/v1/admin/users")
public class UserRestController {
    //final pour eviter la modification de la référence de l’objet AccountService après l’initialisation.
    private final AccountService accountService;

    public UserRestController(AccountService accountService) {
        this.accountService = accountService;
    }
    // Crée un compte utilisateur via l’API REST ; exige le rôle ADMIN.
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    //@Valid pour declencher la verfication des contraintes de validation sur le DTO UserRegisterDTO.
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRegisterDTO request) {
        User createdUser = accountService.register(
                request.getEmail(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName()
        );
        // Transforme l’entité User en DTO pour la réponse.
        UserResponseDTO response = toResponseDto(createdUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    // Transforme l’entité User en DTO pour avoir la confirmation de la création du compte.

    private UserResponseDTO toResponseDto(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
    }


    //Update user (firstName, lastName, email, password) via the API REST; requires the ADMIN role.
    @PatchMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    //
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO request) {

        // Update the User if is a User with the given id exists, otherwise return a 404 Not Found response.
        if (!accountService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        User updatedUser = accountService.updateUser(
            id,
            request.getEmail(),
            request.getFirstName(), 
            request.getLastName()
        );
        UserResponseDTO response = toResponseDto(updatedUser);
        return ResponseEntity.ok(response);
    }
    

}
