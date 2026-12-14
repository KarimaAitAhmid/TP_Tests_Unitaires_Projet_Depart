
package ma.ensa.tp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator = new Calculator();

    // ==============================
    // 1. Cas normaux
    // ==============================

    @Test
    void additionDeuxEntiers() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void soustractionDeuxEntiers() {
        assertEquals(-2, calculator.subtract(3, 5));
    }

    @Test
    void multiplicationDeuxEntiers() {
        assertEquals(24, calculator.multiply(6, 4));
    }

    @Test
    void divisionDeuxEntiers() {
        assertEquals(3.5, calculator.divide(7, 2), 1e-9);
    }

    @Test
    void calculerTotal() {
        assertEquals(360.0, calculator.calculateTotal(120, 3), 1e-9);
    }

    @Test
    void appliquerRemise() {
        assertEquals(450.0, calculator.applyDiscount(500, 10), 1e-9);
    }

    // ==============================
    // 2. Cas limites
    // ==============================

    @Test
    void multiplicationParZero() {
        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionZeroParUnNombre() {
        assertEquals(0.0, calculator.divide(0, 5), 1e-9);
    }

    @Test
    void calculTotalAvecPrixZero() {
        assertEquals(0.0, calculator.calculateTotal(0, 2), 1e-9);
    }

    @Test
    void remiseZeroPourcent() {
        assertEquals(500.0, calculator.applyDiscount(500, 0), 1e-9);
    }

    @Test
    void remiseCentPourcent() {
        assertEquals(0.0, calculator.applyDiscount(500, 100), 1e-9);
    }

    // ==============================
    // 3. Tests des exceptions
    // ==============================

    @Test
    void divisionParZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(5, 0));
    }

    @Test
    void calculTotalAvecPrixNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void calculTotalAvecQuantiteZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void remiseAvecMontantNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void remiseAvecTauxNegatif() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void remiseAvecTauxSuperieurA100() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(100, 101));
    }
}
