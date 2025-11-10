import java.util.Scanner;

public class temperatura {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        System.out.print("Celsius: ");
        double c = s.nextDouble();
        s.close();

        // Conversões
        double f = (c * 9.0/5) + 32;
        double k = c + 273.15;

        // Saída Minimalista e Formatada
        System.out.println("\n--- Conversão ---");
        System.out.printf("Celsius: %.2f °C%n", c);
        System.out.printf("Fahrenheit: %.2f °F%n", f);
        System.out.printf("Kelvin: %.2f K%n", k);
    }
}