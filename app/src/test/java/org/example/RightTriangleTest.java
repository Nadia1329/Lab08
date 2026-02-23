package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RightTriangleTest {
    @Test
    void testArea() {
        RightTriangle t = new RightTriangle(3, 4);
        assertEquals(6, t.getArea(), 0.001);
    }

    @Test
    void testPerimeter() {
        RightTriangle t = new RightTriangle(3, 4);
        double hyp = Math.sqrt(3*3 + 4*4);
        assertEquals(3 + 4 + hyp, t.getPerimeter(), 0.001);
    }

    @Test
    void testNumberOfSides() {
        RightTriangle t = new RightTriangle(3, 4);
        assertEquals(3, t.numberOfSides());
    }
}