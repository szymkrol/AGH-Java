package AdminUnits;

import java.util.ArrayList;
import java.util.List;

public class AdminUnit {
    private final String name;
    private final AdminLevel adminLevel;
    private final double area;
    private final BoundingBox bbox;
    private final List<AdminUnit> children = new ArrayList<>();
    private int population;
    private double density;
    private AdminUnit parent;

    /**
     * Creates new administrative unit.
     *
     * @param name       name
     * @param level      administrative level
     * @param population population (or -1 if unknown)
     * @param area       are (or -1 if unknown)
     * @param density    population density (or -1 if unknown)
     */
    public AdminUnit(String name, AdminLevel level, int population, double area, double density, BoundingBox bb) {
        this.name = name;
        this.adminLevel = level;
        if (population < -1) {
            throw new ValueException("Population cannot have negative value.");
        }
        this.population = population;
        if (area < -1) {
            throw new ValueException("Area cannot have negative value.");
        }
        this.area = area;
        if (density < -1) {
            throw new ValueException("Density cannot have negative value.");
        }
        this.density = density;
        this.bbox = bb;
    }

    @Override
    public String toString() {
        return String.format("Name: %s, typ: %s, population: %d, area: %.4f, population density: %.4f, bbox: %s.", name, adminLevel.toString(), population, area, density, bbox.toString());
    }

    public String getName() {
        return name;
    }

    public AdminLevel getAdminLevel() {
        return adminLevel;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public double getArea() {
        return area;
    }

    public double getDensity() {
        return density;
    }

    public void setDensity(double density) {
        this.density = density;
    }

    public AdminUnit getParent() {
        return parent;
    }

    void setParent(AdminUnit parent) {
        this.parent = parent;
    }

    public BoundingBox getBbox() {
        return bbox;
    }

    void addChild(AdminUnit child) {
        children.add(child);
    }

    public List<AdminUnit> getChildren() {
        return children;
    }

    public AdminUnit copyWithoutRelation() {
        return new AdminUnit(name, adminLevel, population, area, density, bbox.copy());
    }
}