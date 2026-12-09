package travis_ci_tutorial_java;

import static org.junit.Assert.*;
import org.junit.*;

public class SimpleCalculatorTest {
    @Test
    public void testAdd() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(2, calc.add(1, 1));
    }

    @Test
    public void testMinus() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(2, calc.minus(5, 3));
    }

    @Test
    public void testMultiply() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(12, calc.multiply(4, 3));
    }

    @Test
    public void testDivide() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(5, calc.divide(10, 2));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        SimpleCalculator calc = new SimpleCalculator();
        calc.divide(10, 0);
    }

    @Test
    public void testNegativeNumbers() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(-6, calc.multiply(-2, 3));
    }

    @Test
    public void testMultiplyByZero() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(0, calc.multiply(5, 0));
    }
}
