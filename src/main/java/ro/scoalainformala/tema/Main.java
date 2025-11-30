package ro.scoalainformala.tema;

public class Main {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        String expression = "10 cm + 1 m - 10 mm";
        double result = calc.calculate(expression, "mm");

        System.out.println(expression + " = " + (long) result + " mm");
    }
}