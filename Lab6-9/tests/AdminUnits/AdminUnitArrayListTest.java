package AdminUnits;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class AdminUnitArrayListTest {

    @org.junit.jupiter.api.Test
    void selectByName() throws IOException {
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitList wiesiol = list.selectByName("Wiesiółka", false);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(stream);
        wiesiol.list(ps);
        String str = stream.toString();
        assertEquals("Name: Wiesiółka, typ: Miasto, population: 216, area: 1.8237, population density: 118.5576, bbox: ((19.33332, 50.41239), (19.37372, 50.42326)).\n", str);
    }

    @org.junit.jupiter.api.Test
    void selectByNameAndLevel() throws IOException {
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitList reducedList = list.selectByName("azowieck", false, AdminLevel.MIA);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(stream);
        reducedList.list(ps);
        assertFalse(listContains(reducedList, "województwo"));
    }

    @org.junit.jupiter.api.Test
    void removeRoot() throws IOException {
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        while (list.removeRoot("Urząd", false)) ;
        list.removeRoot("Metropolia", false);
        AdminUnitList parishes = list.selectByName("Parafia", false);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(stream);
        parishes.list(ps);
        String str = stream.toString();
        assertEquals("Name: Parafianka, typ: Miasto, population: 152, area: 3.0756, population density: 49.4665, bbox: ((22.01141, 51.53090), (22.04244, 51.56737)).\n", str);
    }

    @org.junit.jupiter.api.Test
    void getNeighboursDistance() throws IOException {
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitList krkList = list.selectByName("Kraków", false, AdminLevel.POW);
        AdminUnit krk = krkList.getAdminUnit(0);
        AdminUnitList neighs = list.getNeighbours(krk, 5);

        assertFalse(listContains(neighs, krk));
        assertTrue(listContains(neighs, "krakowski"));
        assertTrue(listContains(neighs, "proszowicki"));
        assertTrue(listContains(neighs, "wielicki"));
        assertTrue(listContains(neighs, "wadowicki"));
    }

    @org.junit.jupiter.api.Test
    void getNeighbours() throws IOException {
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitList brzeszcze = list.selectByName("Brzeszcze", false);
        AdminUnit u = brzeszcze.getAdminUnit(0);
        AdminUnitList neighs = list.getNeighbours(u, 15);

        assertFalse(listContains(neighs, u));
        assertTrue(listContains(neighs, "Oświęcim"));
        assertTrue(listContains(neighs, "gmina Kęty"));
        assertTrue(listContains(neighs, "gmina Oświęcim"));
        assertTrue(listContains(neighs, "gmina Miedźna"));
        assertTrue(listContains(neighs, "gmina Bojszowy"));
    }

    private boolean listContains(AdminUnitList list, String name) {
        for (int i = 0; i < list.size(); i++) {
            if (list.getAdminUnit(i).getName().contains(name)) {
                return true;
            }
        }
        return false;
    }

    private boolean listContains(AdminUnitList list, AdminUnit unit) {
        for (int i = 0; i < list.size(); i++) {
            if (list.getAdminUnit(i) == unit) {
                return true;
            }
        }
        return false;
    }
}