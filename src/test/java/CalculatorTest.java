import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void dif() {
        assertEquals(4, calculator.dif(10, 6));
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(12, 3));
        assertThrows(ArithmeticException.class, () -> calculator.div(1, 0));
    }

    @Test
    void times() {
        assertEquals(21, calculator.times(7, 3));
    }

    @Test
    void solver() {
        assertEquals(30, calculator.solver());
    }
}