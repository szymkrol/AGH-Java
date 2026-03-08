package AdminUnits;


import information_analysis.csv.CSVReader;
import information_analysis.csv.MissingValueException;
import information_analysis.csv.ReaderException;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.function.Predicate;

public class AdminUnitArrayList implements AdminUnitList {
    static Map<Integer, AdminLevel> levels = new HashMap<>();

    static {
        for (AdminLevel level : AdminLevel.values()) {
            levels.put(
                    level.getNumeric(),
                    level
            );
        }
    }

    private final List<AdminUnit> roots = new ArrayList<>();
    private final List<AdminUnit> units = new ArrayList<>();

    protected void addUnit(AdminUnit unit) {
        units.add(unit);
    }

    /**
     * Reads records and adds them to list.
     *
     * @param filename CSV file
     * @throws IOException     IO exception
     * @throws ReaderException reading CSV file exception
     */
    @Override
    public void read(String filename) throws IOException, ReaderException {
        CSVReader reader = new CSVReader(filename, ",", true);
        Map<Long, AdminUnit> idToAdminUnit = new HashMap<>();
        Map<AdminUnit, Long> adminUnitToParentId = new HashMap<>();
        while (reader.next()) {
            String name = reader.get("name");
            AdminLevel level = levels.get(reader.getInt("admin_level", -1));
            int pop;
            long id, parentId;
            double area, density, x, y;
            try {
                pop = reader.getInt("population");
            } catch (MissingValueException e) {
                pop = -1;
            }
            try {
                area = reader.getDouble("area");
            } catch (MissingValueException e) {
                area = -1;
            }
            try {
                density = reader.getDouble("density");
            } catch (MissingValueException e) {
                density = -1;
            }
            try {
                id = reader.getLong("id");
            } catch (MissingValueException e) {
                throw new MissingValueException(String.format("Record %s has no id", name));
            }
            try {
                parentId = reader.getLong("parent");
            } catch (MissingValueException e) {
                parentId = -1;
            }
            BoundingBox bb = new BoundingBox();
            try {
                x = reader.getDouble("x1");
                y = reader.getDouble("y1");
                bb.addPoint(x, y);
            } catch (MissingValueException _) {
            }
            try {
                x = reader.getDouble("x2");
                y = reader.getDouble("y2");
                bb.addPoint(x, y);
            } catch (MissingValueException _) {
            }
            try {
                x = reader.getDouble("x3");
                y = reader.getDouble("y3");
                bb.addPoint(x, y);
            } catch (MissingValueException _) {
            }
            try {
                x = reader.getDouble("x4");
                y = reader.getDouble("y4");
                bb.addPoint(x, y);
            } catch (MissingValueException _) {
            }
            AdminUnit unit = new AdminUnit(name, level, pop, area, density, bb);
            units.add(unit);
            idToAdminUnit.put(id, unit);
            adminUnitToParentId.put(unit, parentId);
        }

        for (AdminUnit unit : units) {
            if (adminUnitToParentId.get(unit) != -1) {
                long parentId = adminUnitToParentId.get(unit);
                unit.setParent(idToAdminUnit.get(parentId));
            } else {
                unit.setParent(null);
            }
        }

        for (AdminUnit unit : units) {
            if (unit.getParent() != null) {
                unit.getParent().addChild(unit);
            } else {
                roots.add(unit);
            }
        }
        fixMissingValues();
    }

    @Override
    public int size() {
        return units.size();
    }

    @Override
    public AdminUnit getAdminUnit(int index) {
        return units.get(index);
    }

    /**
     * Fills missing population and/or density for one unit.
     *
     * @param unit administrative unit with missing values
     */
    private void fixMissingValuesForUnit(AdminUnit unit) {
        if (unit.getPopulation() == -1 && unit.getDensity() != -1 && unit.getArea() > 0) {
            unit.setPopulation((int) (unit.getDensity() * unit.getArea()));
        }

        if (unit.getDensity() == -1) {
            if (unit.getPopulation() != -1 && unit.getArea() > 0) {
                unit.setDensity(unit.getPopulation() / unit.getArea());
            } else if (unit.getParent() != null) {
                fixMissingValuesForUnit(unit.getParent());
                unit.setDensity(unit.getParent().getDensity());
            } else {
                unit.setDensity(0);
            }
        }

        if (unit.getPopulation() == -1 && unit.getArea() > 0) {
            unit.setPopulation((int) (unit.getDensity() * unit.getArea()));
        }
    }

    /**
     * Fills missing population and/or density for all units.
     */
    private void fixMissingValues() {
        for (AdminUnit unit : units) {
            fixMissingValuesForUnit(unit);
        }
    }

    /**
     * Lists contents.
     *
     * @param out output stream
     */
    @Override
    public void list(PrintStream out) {
        for (AdminUnit unit : units) {
            out.println(unit.toString());
        }
    }

    /**
     * Lists element up to limit beginning with offset.
     *
     * @param out    output stream
     * @param offset beginning index to print to output stream
     * @param limit  number of elements to be printed
     */
    @Override
    public void list(PrintStream out, int offset, int limit) {
        for (int i = offset; i < offset + limit && i < units.size(); i++) {
            out.println(units.get(i).toString());
        }
    }

    /**
     * Returns a new list containing these AdminUnits with names matching pattern.
     *
     * @param pattern name pattern
     * @param regex   if true, treats pattern as regex, else checks if name contains pattern
     * @return resulting list of matching AdminUnits
     */
    @Override
    public AdminUnitArrayList selectByName(String pattern, boolean regex) {
        AdminUnitArrayList ret = new AdminUnitArrayList();
        for (AdminUnit unit : units) {
            if (regex) {
                if (unit.getName().matches(pattern)) {
                    ret.addUnit(unit);
                }
            } else {
                if (unit.getName().contains(pattern)) {
                    ret.addUnit(unit);
                }
            }
        }
        return ret;
    }

    /**
     * Returns a new list containing these AdminUnits with names matching pattern.
     *
     * @param pattern       name pattern
     * @param regex         if true, treats pattern as regex, else checks if name contains pattern
     * @param expectedLevel administrative level of the unit to be found
     * @return resulting list of matching AdminUnits
     */
    @Override
    public AdminUnitArrayList selectByName(String pattern, boolean regex, AdminLevel expectedLevel) {
        AdminUnitArrayList ret = new AdminUnitArrayList();
        for (AdminUnit unit : units) {
            if (regex) {
                if (unit.getName().matches(pattern) && unit.getAdminLevel() == expectedLevel) {
                    ret.addUnit(unit);
                }
            } else {
                if (unit.getName().contains(pattern) && unit.getAdminLevel() == expectedLevel) {
                    ret.addUnit(unit);
                }
            }
        }
        return ret;
    }

    /**
     * Recursive deletion of a unit and all its children.
     *
     * @param unit root of a tree to be deleted
     */
    private void removeRecursively(AdminUnit unit) {
        for (AdminUnit child : new ArrayList<>(unit.getChildren())) {
            removeRecursively(child);
        }
        if (unit.getParent() != null) {
            unit.getParent().getChildren().remove(unit);
        }
        units.remove(unit);
    }

    /**
     * Removes a unit being a root and all its subtree,
     * if its name matches given pattern (removes the first one matching).
     *
     * @param pattern name pattern
     * @param regex   if true, treats pattern as regex, else checks if name contains pattern
     * @return true if a tree has been deleted, else false
     */
    @Override
    public boolean removeRoot(String pattern, boolean regex) {
        Iterator<AdminUnit> it = roots.iterator();
        while (it.hasNext()) {
            AdminUnit root = it.next();
            boolean matches = regex ? root.getName().matches(pattern)
                    : root.getName().contains(pattern);
            if (matches) {
                removeRecursively(root);
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a list of administrative units neighbouring with {@code selectedUnit} having the same {@code AdminLevel}.
     *
     * @param selectedUnit - unit, whose neighbours are to be determined
     * @param maxDistance  - parameter used only for {@code AdminLevel.POW}, maximal distance from the center of {@code selectedUnit}
     *                     to the centers of neighbours.
     * @return list filled with neighbours
     */
    @Override
    public AdminUnitList getNeighbours(AdminUnit selectedUnit, double maxDistance) {
        AdminUnitArrayList res = new AdminUnitArrayList();
        for (AdminUnit unit : units) {
            if (unit == selectedUnit) {
                continue;
            }
            if (unit.getAdminLevel() == selectedUnit.getAdminLevel()) {
                if (unit.getBbox().intersects(selectedUnit.getBbox())) {
                    res.addUnit(unit);
                } else if (selectedUnit.getAdminLevel() == AdminLevel.POW) {
                    if (unit.getBbox().isEmpty()) {
                        continue;
                    }
                    if (unit.getBbox().distanceTo(selectedUnit.getBbox()) <= maxDistance) {
                        res.addUnit(unit);
                    }
                }
            }
        }
        return res;
    }

    /**
     * Returns a list of administrative units neighbouring with {@code selectedUnit} having the same {@code AdminLevel}.
     * Uses the tree structure of administrative levels. Works only by intersecting {@code BoundingBox}.
     *
     * @param selectedUnit - unit, whose neighbours are to be determined
     * @return list filled with neighbours
     */
    public AdminUnitList getNeighboursRTree(AdminUnit selectedUnit) {
        if (selectedUnit.getAdminLevel() == AdminLevel.WOJ) {
            return getNeighbours(selectedUnit, 15);
        }
        LinkedList<AdminUnit> queue = new LinkedList<>();
        for (AdminUnit unit : roots) {
            if (unit.getBbox().intersects(selectedUnit.getBbox())) {
                queue.add(unit);
            }
        }

        AdminUnitArrayList res = new AdminUnitArrayList();
        while (!queue.isEmpty()) {
            AdminUnit unit = queue.removeFirst();
            if (unit == selectedUnit) {
                continue;
            }
            if (unit.getAdminLevel() == selectedUnit.getAdminLevel()) {
                if (unit.getBbox().intersects(selectedUnit.getBbox())) {
                    res.addUnit(unit);
                }
            } else {
                for (AdminUnit child : unit.getChildren()) {
                    if (child.getBbox().intersects(selectedUnit.getBbox())) {
                        queue.add(child);
                    }
                }
            }
        }
        return res;
    }

    @Override
    public AdminUnitList sortInplaceByName() {
        units.sort(new AdminNameComparator());
        return this;
    }

    @Override
    public AdminUnitList sortInplaceByArea() {
        units.sort(new Comparator<>() {
            @Override
            public int compare(AdminUnit o1, AdminUnit o2) {
                return Double.compare(o1.getArea(), o2.getArea());
            }
        });
        return this;
    }

    @Override
    public AdminUnitList sortInplaceByPopulation() {
        units.sort((a, b) -> Integer.compare(a.getPopulation(), b.getPopulation()));
        return this;
    }

    @Override
    public AdminUnitList sortInplace(Comparator<AdminUnit> cmp) {
        units.sort(cmp);
        return this;
    }

    @Override
    public AdminUnitList sort(Comparator<AdminUnit> cmp) {
        AdminUnitArrayList res = (AdminUnitArrayList) this.copy();
        res.units.sort(cmp);
        return res;
    }

    @Override
    public AdminUnitList filter(Predicate<AdminUnit> pred) {
        return filter(pred, 0, Integer.MAX_VALUE);
    }

    @Override
    public AdminUnitList filter(Predicate<AdminUnit> pred, int limit) {
        return filter(pred, 0, limit);
    }

    @Override
    public AdminUnitList filter(Predicate<AdminUnit> pred, int offset, int limit) {
        List<AdminUnit> originalFilteredUnits = units.stream().filter(pred).skip(offset).limit(limit).toList();

        AdminUnitArrayList res = new AdminUnitArrayList();
        Map<AdminUnit, AdminUnit> mapping = new HashMap<>();

        for (AdminUnit unit : originalFilteredUnits) {
            AdminUnit newUnit = unit.copyWithoutRelation();
            mapping.put(unit, newUnit);
            res.addUnit(newUnit);
        }

        for (AdminUnit oldUnit : originalFilteredUnits) {
            AdminUnit newUnit = mapping.get(oldUnit);
            AdminUnit oldParent = oldUnit.getParent();

            if (oldParent != null) {
                AdminUnit newParent = mapping.get(oldParent);
                newUnit.setParent(newParent);
                if (newParent != null) {
                    newParent.addChild(newUnit);
                } else {
                    res.roots.add(newUnit);
                }
            } else {
                res.roots.add(newUnit);
            }
        }
        return res;
    }

    @Override
    public AdminUnitList copy() {
        AdminUnitArrayList res = new AdminUnitArrayList();

        Map<AdminUnit, AdminUnit> mapping = new HashMap<>();

        for (AdminUnit unit : this.units) {
            AdminUnit newUnit = unit.copyWithoutRelation();
            res.addUnit(newUnit);
            mapping.put(unit, newUnit);
        }

        for (AdminUnit oldUnit : this.units) {
            AdminUnit newUnit = mapping.get(oldUnit);

            if (oldUnit.getParent() != null) {
                AdminUnit newParent = mapping.get(oldUnit.getParent());
                newUnit.setParent(newParent);
                if (newParent != null) {
                    newParent.addChild(newUnit);
                }
            }
        }

        for (AdminUnit oldRoot : this.roots) {
            res.roots.add(mapping.get(oldRoot));
        }

        return res;
    }

    private static class AdminNameComparator implements Comparator<AdminUnit> {
        @Override
        public int compare(AdminUnit o1, AdminUnit o2) {
            return o1.getName().compareTo(o2.getName());
        }
    }
}



