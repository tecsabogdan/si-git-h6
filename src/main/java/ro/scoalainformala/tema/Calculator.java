package ro.scoalainformala.tema;

public class Calculator {
    public double calculate(String expression, String outputUnit) {
        String[] tokens = expression.trim().split("\\s+");

        long totalMm = toMm(tokens[0], tokens[1]);

        for (int i = 2; i < tokens.length; i += 3) {
            String operator = tokens[i];
            long valueMm = toMm(tokens[i + 1], tokens[i + 2]);

            if (operator.equals("+")) {
                totalMm += valueMm;
            } else if (operator.equals("-")) {
                totalMm -= valueMm;
            } else {
                System.out.println("Eroare: Operator necunoscut: " + operator);
            }
        }
        return fromMm(totalMm, outputUnit);
    }

    public long toMm(String valueString, String unitString) {
        long value = Long.parseLong(valueString);

        return switch (unitString.toLowerCase()) {
            case "mm" -> value;
            case "cm" -> value * 10;
            case "dm" -> value * 100;
            case "m" -> value * 1000;
            case "km" -> value * 1_000_000;
            default -> {
                System.out.println("Eroare: unitate necunoscută -> " + unitString);
                yield 0;
            }
        };
    }

    public double fromMm(long mm, String unitString) {
        return switch (unitString.toLowerCase()) {
            case "mm" -> mm;
            case "cm" -> mm / 10.0;
            case "dm" -> mm / 100.0;
            case "m" -> mm / 1000.0;
            case "km" -> mm / 1_000_000.0;
            default -> {
                System.out.println("Eroare: unitate necunoscută -> " + unitString);
                yield 0.0;
            }
        };
    }
}