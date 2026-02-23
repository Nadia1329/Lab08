package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IsoscelesRightTriangleTest {
    @Test
    void testArea() {
        IsoscelesRightTriangle t = new IsoscelesRightTriangle(5);
        assertEquals(0.5 * 5 * 5, t.getArea(), 0.001);
    }

    @Test
    void testPerimeter() {
        IsoscelesRightTriangle t = new IsoscelesRightTriangle(5);
        double hyp = Math.sqrt(5*5 + 5*5);
        assertEquals(5 + 5 + hyp, t.getPerimeter(), 0.001);
    }

    @Test
    void testNumberOfSides() {
        IsoscelesRightTriangle t = new IsoscelesRightTriangle(5);
        assertEquals(3, t.numberOfSides());
    }
}
