package ru.itmo.se;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.itmo.se.utils.Trigonometric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TrigonometricTest {

    private static final double EPSILON = 1e-10;
    private static final double DELTA = 1e-9;

    @ParameterizedTest(name = "x = {0}, ожидается {1}")
    @CsvSource({
            "0.52359877559, 0.86602540378", // PI/6
            "0.78539816339, 0.70710678118", // PI/4
            "1.04719755119, 0.5" // PI/3
    })
    @DisplayName("1. Классические табличные значения")
    public void testClassicalValues(double x, double expected) {
        assertEquals(expected, Trigonometric.cos(x, EPSILON), DELTA);
    }

    @ParameterizedTest(name = "x = {0}, ожидается {1}")
    @CsvSource({
            "-3.14159265359, -1.0", // -PI
            "-1.57079632679, 0.0", // -PI/2
            "0.0, 1.0", // 0
            "1.57079632679, 0.0", // PI/2
            "3.14159265359, -1.0" // PI
    })
    @DisplayName("2. Граничные значения")
    public void testBoundaryValues(double x, double expected) {
        assertEquals(expected, Trigonometric.cos(x, EPSILON), DELTA);
    }

    @ParameterizedTest(name = "x = {0}, ожидается {1}")
    @CsvSource({
            "2.09439510239, -0.5", // 2PI/3, II четверть
            "-2.35619449019, -0.707106781187", // -3PI/4, III четверть
            "-0.523598775598, 0.866025403784" // -PI/6, IV четверть
    })
    @DisplayName("3. Классы эквивалентности по четвертям")
    public void testEquivalenceClasses(double x, double expected) {
        assertEquals(expected, Trigonometric.cos(x, EPSILON), DELTA);
    }

    @ParameterizedTest(name = "x = {0}, ожидается {1}")
    @CsvSource({
            "3.92699081699, -0.707106781187", // 5PI/4 (PI < ... < 2PI)
            "7.85398163397, 0.0", // 5PI/2 (... > 2PI)
            "-5.49778714378,  0.707106781187", // -7PI/4 (-2PI < ... < -PI)
            "-9.42477796077, -1.0" // -3PI (... < -2PI)
    })
    @DisplayName("4. Выход за границы [-PI, PI]")
    public void testOutOfBoundsNormalization(double x, double expected) {
        assertEquals(expected, Trigonometric.cos(x, EPSILON), DELTA);
    }

    @ParameterizedTest(name = "Угол x = {0}")
    @ValueSource(doubles = {0.314159265359, // PI/10
            2.19911485751, // 7PI/10
            4.08407044967, // 13PI/10
            5.96902604182}) // 19PI/10
    @DisplayName("5. Проверка чётности: cos(x) == cos(-x)")
    public void testEvenness(double x) {
        double positiveCos = Trigonometric.cos(x, EPSILON);
        double negativeCos = Trigonometric.cos(-x, EPSILON);
        assertEquals(positiveCos, negativeCos, DELTA);
    }

    @Test
    @DisplayName("6. Проверки на INFINITY и NaN")
    public void testInfinityAndNaN() {
        assertTrue(Double.isNaN(Trigonometric.cos(Double.POSITIVE_INFINITY, EPSILON)), "POSITIVE_INFINITY должно давать NaN");
        assertTrue(Double.isNaN(Trigonometric.cos(Double.NEGATIVE_INFINITY, EPSILON)), "NEGATIVE_INFINITY должно давать NaN");
        assertTrue(Double.isNaN(Trigonometric.cos(Double.NaN, EPSILON)), "NaN должно давать NaN");
    }


}
