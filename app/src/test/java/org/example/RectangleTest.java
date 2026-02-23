package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {
    @Test
    void testArea() {
        Rectangle r = new Rectangle(4, 6);
        assertEquals(24, r.getArea(), 0.001);
    }

    @Test
    void testPerimeter() {
        Rectangle r = new Rectangle(4, 6);
        assertEquals(20, r.getPerimeter(), 0.001);
    }

    @Test
    void testNumberOfSides() {
        Rectangle r = new Rectangle(4, 6);
        assertEquals(4, r.numberOfSides());
    }
}
