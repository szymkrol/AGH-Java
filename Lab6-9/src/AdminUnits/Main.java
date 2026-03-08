package AdminUnits;


import information_analysis.csv.ReaderException;

import java.io.IOException;
import java.util.Comparator;
import java.util.Locale;

public class Main {
    static void main() throws IOException, ReaderException {
        listHead();
        selection();
        removeVoivodeships();
        removeSpecialUnits();
        compareSearchTime();
        query0();
        query1();
        query2();
        query3();
    }

    static void listHead() throws IOException, ReaderException {
        System.out.println("Listing head of file");
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        list.list(System.out, 0, 10);
    }

    static void selection() throws IOException, ReaderException {
        System.out.println("Listing with selection");
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitList reducedRegex = list.selectByName(".*małop.*", true);
        reducedRegex.list(System.out);
        AdminUnitList reduced = list.selectByName("Sosn", false);
        reduced.list(System.out);
    }

    static void removeVoivodeships() throws IOException, ReaderException {
        System.out.println("Removing all voivodeships");
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        while (list.removeRoot("województwo", false)) ;
        list.list(System.out, 0, 20);
    }

    static void removeSpecialUnits() throws IOException, ReaderException {
        System.out.println("Removing special administartive units");
        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        while (list.removeRoot("Urząd", false)) ;
        list.removeRoot("Metropolia", false);
        AdminUnitList parishes = list.selectByName("Parafia", false);
        parishes.list(System.out);
    }

    static void compareSearchTime() throws IOException {
        System.out.println("Calculating search times");

        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");

        double t1 = System.nanoTime() / 1e6;
        for (int i = 0; i < list.size(); i++) {
            AdminUnit u = list.getAdminUnit(i);
            try {
                list.getNeighbours(u, 15);
            } catch (BoundingBoxException _) {
            }
        }
        double t2 = System.nanoTime() / 1e6;
        System.out.printf(Locale.UK, "t2-t1=%f\n", t2 - t1);

        t1 = System.nanoTime() / 1e6;
        for (int i = 0; i < list.size(); i++) {
            AdminUnit u = list.getAdminUnit(i);
            try {
                list.getNeighboursRTree(u);
            } catch (BoundingBoxException _) {
            }
        }
        t2 = System.nanoTime() / 1e6;
        System.out.printf(Locale.UK, "t2-t1=%f\n", t2 - t1);
        System.out.print("Timing is not correct; it only accounts for finding regions by intersecting BoundingBoxes in Semi-RTree search.");

    }

    static void query0() throws IOException {
        System.out.println("Query 0");

        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitQuery query = new AdminUnitQuery()
                .selectFrom(list)
                .where(a -> a.getArea() > 1000)
                .or(a -> a.getName().startsWith("Sz"))
                .sort(Comparator.comparingDouble(AdminUnit::getArea))
                .limit(100);
        query.execute().list(System.out);
    }

    static void query1() throws IOException {
        System.out.println("Query 1");

        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitQuery query = new AdminUnitQuery()
                .selectFrom(list)
                .where(a -> a.getDensity() > 1000)
                .and(a -> a.getArea() > 50 && a.getArea() < 500)
                .sort((a, b) -> Double.compare(b.getDensity(), a.getDensity()))
                .limit(5);
        query.execute().list(System.out);
    }

    static void query2() throws IOException {
        System.out.println("Query 2");

        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitQuery query = new AdminUnitQuery()
                .selectFrom(list)
                .where(a -> a.getPopulation() > 500000)
                .sort((a, b) -> a.getName().compareTo(b.getName()))
                .limit(20);
        query.execute().list(System.out);
    }

    static void query3() throws IOException {
        System.out.println("Query 3");

        AdminUnitList list = new AdminUnitArrayList();
        list.read("data/admin_units.csv");
        AdminUnitQuery query = new AdminUnitQuery()
                .selectFrom(list)
                .where(a -> a.getName().startsWith("K"))
                .and(a -> a.getAdminLevel() == AdminLevel.POW)
                .sort((a, b) -> Double.compare(a.getArea(), b.getArea()))
                .limit(10);
        query.execute().list(System.out);
    }
}
