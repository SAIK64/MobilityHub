package projet.saik.service;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import projet.saik.model.CountryIso;
import projet.saik.model.EmergencyInfo;

/**
 * Référentiel local, sans appel réseau. Les valeurs sont des numéros nationaux
 * généraux ; elles doivent être revérifiées auprès des autorités avant le départ.
 */
public final class EmergencyService {
    private EmergencyService() {}

    private static final Map<CountryIso, EmergencyInfo> DATA;
    static {
        Map<CountryIso, EmergencyInfo> data = new LinkedHashMap<>();
        add(data, CountryIso.FR, "112", "17", "15", "18", "112 : numéro d'urgence européen");
        add(data, CountryIso.DE, "112", "110", "112", "112", "Police : 110 ; ambulance et pompiers : 112");
        add(data, CountryIso.ES, "112", "091", "061", "080", "112 : urgence générale");
        add(data, CountryIso.IT, "112", "112", "118", "115", "112 : numéro d'urgence général");
        add(data, CountryIso.PT, "112", "112", "112", "112", "Numéro européen d'urgence");
        add(data, CountryIso.GB, "999 / 112", "999 / 112", "999 / 112", "999 / 112", "999 ou 112");
        add(data, CountryIso.IE, "112 / 999", "112 / 999", "112 / 999", "112 / 999", "112 ou 999");
        add(data, CountryIso.BE, "112", "101", "112", "112", "Police : 101 ; ambulance et pompiers : 112");
        add(data, CountryIso.NL, "112", "112", "112", "112", "Numéro d'urgence général");
        add(data, CountryIso.CH, "112", "117", "144", "118", "112 fonctionne également ; police 117, ambulance 144, pompiers 118");
        add(data, CountryIso.AT, "112", "133", "144", "122", "Police 133, ambulance 144, pompiers 122");
        add(data, CountryIso.GR, "112", "100", "166", "199", "112 : urgence générale");
        add(data, CountryIso.US, "911", "911", "911", "911", "911 : urgence générale");
        add(data, CountryIso.CA, "911", "911", "911", "911", "911 : urgence générale");
        add(data, CountryIso.AU, "000", "000", "000", "000", "000 : urgence générale ; 112 depuis un mobile");
        add(data, CountryIso.NZ, "111", "111", "111", "111", "111 : urgence générale");
        add(data, CountryIso.JP, "110 / 119", "110", "119", "119", "Police 110 ; ambulance et pompiers 119");
        add(data, CountryIso.KR, "112 / 119", "112", "119", "119", "Police 112 ; ambulance et pompiers 119");
        add(data, CountryIso.TH, "191 / 1669", "191", "1669", "199", "Police 191 ; ambulance 1669 ; pompiers 199");
        add(data, CountryIso.MX, "911", "911", "911", "911", "911 : urgence générale");
        add(data, CountryIso.BR, "190 / 192 / 193", "190", "192", "193", "Police 190 ; ambulance 192 ; pompiers 193");
        add(data, CountryIso.MA, "19 / 15", "19", "15", "15", "Police 19 ; ambulance et pompiers 15 (selon zone)");
        add(data, CountryIso.TR, "112", "112", "112", "112", "112 : urgence générale");
        add(data, CountryIso.IN, "112", "112", "112", "112", "112 : urgence générale");
        add(data, CountryIso.SG, "999 / 995", "999", "995", "995", "Police 999 ; ambulance et pompiers 995");
        add(data, CountryIso.AE, "999 / 998 / 997", "999", "998", "997", "Police 999 ; ambulance 998 ; pompiers 997");
        add(data, CountryIso.CN, "110 / 120", "110", "120", "119", "Police 110 ; ambulance 120 ; pompiers 119");
        add(data, CountryIso.RU, "112", "102", "103", "101", "Police 102 ; ambulance 103 ; pompiers 101");
        add(data, CountryIso.SA, "999", "999", "997", "998", "Police 999 ; ambulance 997 ; pompiers 998");
        add(data, CountryIso.ID, "112", "110", "118", "113", "Police 110 ; ambulance 118 ; pompiers 113");
        add(data, CountryIso.PH, "911", "117", "1555", "160", "Police 117 ; ambulance 1555 ; pompiers 160");
        add(data, CountryIso.VN, "113 / 114 / 115", "113", "114", "115", "Police 113 ; ambulance 114 ; pompiers 115");
        add(data, CountryIso.MY, "999 / 112", "999", "999", "999", "Police 999 ; ambulance et pompiers 999");
        add(data, CountryIso.KW, "112", "112", "112", "112", "Numéro d'urgence général");
        add(data, CountryIso.QA, "999", "999", "999", "999", "Numéro d'urgence général");
        add(data, CountryIso.BH, "999", "999", "999", "999", "Numéro d'urgence général");
        add(data, CountryIso.OM, "999", "999", "999", "999", "Numéro d'urgence général");
        add(data, CountryIso.JO, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.LB, "112", "112", "112", "112", "Numéro d'urgence général");
        add(data, CountryIso.EG, "122 / 123", "122", "123", "180", "Police 122 ; ambulance 123 ; pompiers 180");
        add(data, CountryIso.KE, "999", "999", "999", "999", "Numéro d'urgence général");
        add(data, CountryIso.ZA, "10111", "10111", "10177", "10177", "Police 10111 ; ambulance 10177 ; pompiers 10177");
        add(data, CountryIso.NG, "112", "112", "112", "112", "Numéro d'urgence général");
        add(data, CountryIso.AR, "911", "911", "107", "100", "Police 911 ; ambulance 107 ; pompiers 100");
        add(data, CountryIso.CL, "133 / 131 / 132", "133", "131", "132", "Police 133 ; ambulance 131 ; pompiers 132");
        add(data, CountryIso.CO, "123", "123", "123", "123", "Numéro d'urgence général");
        add(data, CountryIso.PE, "105 / 106", "105", "106", "116", "Police 105 ; ambulance 106 ; pompiers 116");
        add(data, CountryIso.UY, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.VE, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.CL, "133 / 131 / 132", "133", "131", "132", "Police 133 ; ambulance 131 ; pompiers 132");
        add(data, CountryIso.EC, "911", "911", "911", "911", "Numéro d'urgence général  ");
        add(data, CountryIso.PY, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.BO, "110 / 118", "110", "118", "119", "Police 110 ; ambulance 118 ; pompiers 119");
        add(data, CountryIso.PE, "105 / 106", "105", "106", "116", "Police 105 ; ambulance 106 ; pompiers 116");
        add(data, CountryIso.GT, "110 / 120", "110", "120", "123", "Police 110 ; ambulance 120 ; pompiers 123");
        add(data, CountryIso.SV, "911", "911", "132", "132", "Police 911 ; ambulance 132 ; pompiers 132");
        add(data, CountryIso.HN, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.CR, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.NI, "118", "118", "118", "118", "Numéro d'urgence général");
        add(data, CountryIso.PA, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.DO, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.CU, "106", "106", "106", "106", "Numéro d'urgence général");
        add(data, CountryIso.JM, "119", "119", "119", "119", "Numéro d'urgence général");
        add(data, CountryIso.TT, "999", "999", "811", "999", "Numéro d'urgence général");
        add(data, CountryIso.BZ, "911", "911", "911", "911", "Numéro d'urgence général");
        add(data, CountryIso.AF, "119", "119", "119", "119", "Numéro d'urgence général");
        add(data, CountryIso.PK, "15 / 1122", "15", "1122", "115", "15 : police ; 1122 : ambulance ; 115 : pompiers");
        add(data, CountryIso.BD, "999", "999", "999", "999", "Numéro d'urgence général");
        add(data, CountryIso.LK, "119", "119", "119", "119", "Numéro d'urgence général");
        add(data, CountryIso.NP, "100 / 102", "100", "102", "101", "Police 100 ; ambulance 102 ; pompiers 101");   
        add(data, CountryIso.BT, "110 / 112", "110", "112", "113", "Police 110 ; ambulance 112 ; pompiers 113");
        add(data, CountryIso.MN, "102 / 103 / 105", "102", "103", "105", "Police 102 ; ambulance 103 ; pompiers 105");
        DATA = Collections.unmodifiableMap(data);
    }

    private static void add(Map<CountryIso, EmergencyInfo> map, CountryIso iso,
            String emergency, String police, String ambulance, String fire, String notes) {
        map.put(iso, new EmergencyInfo(emergency, police, ambulance, fire, notes));
    }

    public static Map<CountryIso, EmergencyInfo> all() { return DATA; }
    public static EmergencyInfo find(CountryIso iso) { return DATA.get(iso); }
}
