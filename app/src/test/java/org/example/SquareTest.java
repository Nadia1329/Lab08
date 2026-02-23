package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SquareTest {

    @Test
    void testArea() {
        Square s = new Square(5);
        assertEquals(25, s.getArea(), 0.001);
    }

    @Test 
    void testPerimeter() {
        Square s = new Square(5);
        assertEquals(20, s.getPerimeter(), 0.001);
    }

    @Test
    void testNumberOfSides() {
        Square s = new Square(5);
        assertEquals(4, s.numberOfSides());
    }
}