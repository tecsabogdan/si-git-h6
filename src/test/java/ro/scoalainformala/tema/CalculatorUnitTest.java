package ro.scoalainformala.tema;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorUnitTest {

    Calculator calculator = new Calculator();

    @Test
    void testCalculateAddition() {
        String expression = "10 cm + 1 m + 500 mm";
        double result = calculator.calculate(expression, "mm");
        assertEquals(1600.0, result);
    }

    @Test
    void testCalculateAdditionSameUnits() {
        String expression = "1000 mm + 2000 mm + 3000 mm";
        double result = calculator.calculate(expression, "mm");
        assertEquals(6000.0, result);
    }

    @Test
    void testCalculateSubtraction() {
        String expression = "2 m - 50 cm - 300 mm";
        double result = calculator.calculate(expression, "cm");
        assertEquals(120.0, result);
    }

    @Test
    void testCalculateSubtractionSameUnits() {
        String expression = "5000 mm - 2000 mm - 1000 mm";
        double result = calculator.calculate(expression, "mm");
        assertEquals(2000.0, result);
    }

    @Test
    void testToMmValidUnits() {
        assertEquals(1000, calculator.toMm("1000", "mm"));
        assertEquals(10000, calculator.toMm("1000", "cm"));
        assertEquals(100000, calculator.toMm("1000", "dm"));
        assertEquals(1_000_000, calculator.toMm("1000", "m"));
        assertEquals(1_000_000_000, calculator.toMm("1000", "km"));
    }

    @Test
    void testFromMmValidUnits() {
        assertEquals(100.0, calculator.fromMm(1000, "cm"));
        assertEquals(10.0, calculator.fromMm(1000, "dm"));
        assertEquals(1.0, calculator.fromMm(1000, "m"));
        assertEquals(0.001, calculator.fromMm(1000, "km"));
    }

    @ParameterizedTest
    @org.junit.jupiter.params.provider.CsvSource({
            "10 cm + 1 m - 10 mm, mm, 1090.0",
            "5 m + 200 cm - 5000 mm, m, 2.0",
            "1000 mm + 2 m + 3 dm, cm, 330.0"
    })
    void testCalculateVariousExpressions(String expression, String outputUnit, double expected) {
        double result = calculator.calculate(expression, outputUnit);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource("expressionProvider")
    void testCalculateVariousExpressions2(String expression, String outputUnit, double expected) {
        double result = calculator.calculate(expression, outputUnit);
        assertEquals(expected, result);
    }

    public static Stream<Arguments> expressionProvider() {
        return Stream.of(
                Arguments.of("10 cm + 1 m - 10 mm", "mm", 1090.0),
                Arguments.of("5 m + 200 cm - 5000 mm", "m", 2.0),
                Arguments.of("1000 mm + 2 m + 3 dm", "cm", 330.0)
        );
    }

    @ParameterizedTest
    @MethodSource("invalidUnitProvider")
    void testToMmInvalidUnits(String valueString, String unitString) {
        long result = calculator.toMm(valueString, unitString);
        assertEquals(0, result);
    }

    public static Stream<Arguments> invalidUnitProvider() {
        return Stream.of(
                Arguments.of("1000", "inch"),
                Arguments.of("500", "feet"),
                Arguments.of("200", "yard")
        );
    }

    @ParameterizedTest
    @MethodSource("toMMMProvider")
    void testToMmValidUnitsParmetrized(String inputValue, String unit, long expectedMm) {
        long result = calculator.toMm(inputValue, unit);
        assertEquals(expectedMm, result);
    }

    public static Stream<Arguments> toMMMProvider() {
        return Stream.of(
                Arguments.of("1000", "mm", 1000L),
                Arguments.of("1000", "cm", 10000L),
                Arguments.of("1000", "dm", 100000L),
                Arguments.of("1000", "m", 1_000_000L),
                Arguments.of("1000", "km", 1_000_000_000L)
        );
    }

    @ParameterizedTest
    @MethodSource("fromMmProvider")
    void testFromMmValidUnitsParmetrized(long inputMm, String unit, double expectedValue) {
        double result = calculator.fromMm(inputMm, unit);
        assertEquals(expectedValue, result);
    }

    public static Stream<Arguments> fromMmProvider() {
        return Stream.of(
                Arguments.of(1000L, "cm", 100.0),
                Arguments.of(1000L, "dm", 10.0),
                Arguments.of(1000L, "m", 1.0),
                Arguments.of(1000L, "km", 0.001)
        );
    }
}