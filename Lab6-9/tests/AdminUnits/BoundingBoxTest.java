package AdminUnits;

import static org.junit.jupiter.api.Assertions.*;

public class BoundingBoxTest {

    @org.junit.jupiter.api.Test
    void emptyConstructorCreatesEmptyBox() {
        BoundingBox bb = new BoundingBox();
        assertTrue(bb.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void addPointToEmptyBoxSetsBoxToPoint() {
        BoundingBox bb = new BoundingBox();
        bb.addPoint(10, 20);
        assertFalse(bb.isEmpty());
        assertEquals(10, bb.getXmin());
        assertEquals(10, bb.getXmax());
        assertEquals(20, bb.getYmin());
        assertEquals(20, bb.getYmax());
    }

    @org.junit.jupiter.api.Test
    void addPointExpandsBox() {
        BoundingBox bb = new BoundingBox(0, 0, 10, 10);
        bb.addPoint(15, -5);
        assertEquals(-5, bb.getYmin());
        assertEquals(15, bb.getXmax());
    }

    @org.junit.jupiter.api.Test
    void containsPointTrue() {
        BoundingBox bb = new BoundingBox(0, 0, 10, 10);
        assertTrue(bb.contains(5, 5));
    }

    @org.junit.jupiter.api.Test
    void containsPointFalse() {
        BoundingBox bb = new BoundingBox(0, 0, 10, 10);
        assertFalse(bb.contains(20, 5));
    }

    @org.junit.jupiter.api.Test
    void containsBoundingBoxTrue() {
        BoundingBox a = new BoundingBox(0, 0, 10, 10);
        BoundingBox b = new BoundingBox(2, 2, 4, 4);
        assertTrue(a.contains(b));
    }

    @org.junit.jupiter.api.Test
    void containsBoundingBoxFalse() {
        BoundingBox a = new BoundingBox(0, 0, 10, 10);
        BoundingBox b = new BoundingBox(-5, 1, 4, 4);
        assertFalse(a.contains(b));
    }

    @org.junit.jupiter.api.Test
    void intersectsTrue() {
        BoundingBox a = new BoundingBox(0, 0, 10, 10);
        BoundingBox b = new BoundingBox(5, 5, 15, 15);
        assertTrue(a.intersects(b));
    }

    @org.junit.jupiter.api.Test
    void intersectsFalse() {
        BoundingBox a = new BoundingBox(0, 0, 10, 10);
        BoundingBox b = new BoundingBox(20, 20, 30, 30);
        assertFalse(a.intersects(b));
    }

    @org.junit.jupiter.api.Test
    void addMergesBoundingBoxes() {
        BoundingBox a = new BoundingBox(0, 0, 10, 10);
        BoundingBox b = new BoundingBox(-5, 5, 5, 20);
        BoundingBox c = a.add(b);

        assertEquals(-5, c.getXmin());
        assertEquals(0, c.getYmin());
        assertEquals(10, c.getXmax());
        assertEquals(20, c.getYmax());
    }
}