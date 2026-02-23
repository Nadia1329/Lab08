package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {
    
    @Test
    void testArea() {
        Circle c = new Circle(2);
        assertEquals(Math.PI * 4, c.getArea(), 0.001);
    }

    @Test
    void testPerimeter() {
        Circle c = new Circle(2);
        assertEquals(2 * Math.PI * 2, c.getPerimeter(), 0.001);
    }
}
