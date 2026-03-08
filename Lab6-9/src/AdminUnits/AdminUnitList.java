package AdminUnits;

import information_analysis.csv.ReaderException;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Comparator;
import java.util.function.Predicate;

public interface AdminUnitList {
    void read(String filename) throws IOException, ReaderException;

    int size();

    AdminUnit getAdminUnit(int index);

    void list(PrintStream out);

    void list(PrintStream out, int offset, int limit);

    AdminUnitList selectByName(String pattern, boolean regex);

    AdminUnitList selectByName(String pattern, boolean regex, AdminLevel expectedLevel);

    boolean removeRoot(String pattern, boolean regex);

    AdminUnitList getNeighbours(AdminUnit selectedUnit, double maxDistance);

    AdminUnitList getNeighboursRTree(AdminUnit selectedUnit);

    AdminUnitList sortInplaceByName();

    AdminUnitList sortInplaceByArea();

    AdminUnitList sortInplaceByPopulation();

    AdminUnitList sortInplace(Comparator<AdminUnit> cmp);

    AdminUnitList sort(Comparator<AdminUnit> cmp);

    AdminUnitList filter(Predicate<AdminUnit> pred);

    AdminUnitList filter(Predicate<AdminUnit> pred, int limit);

    AdminUnitList filter(Predicate<AdminUnit> pred, int offset, int limit);

    AdminUnitList copy();

}