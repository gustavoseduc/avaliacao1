import java.util.Scanner;

public class sistemanota {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] n = new double[8];

        System.out.println("Insira as 8 notas:");

        // Leitura das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print((i + 1) + "ª Nota: ");
            n[i] = sc.nextDouble();
        }
        sc.close();

        // Cálculos e declarações em linha
        double m1b = (n[0] + n[1]) / 2, m2b = (n[2] + n[3]) / 2;
        double m3b = (n[4] + n[5]) / 2, m4b = (n[6] + n[7]) / 2;
        double m1s = (m1b + m2b) / 2, m2s = (m3b + m4b) / 2;
        double mF = (m1s + m2s) / 2;

        // Apresentação dos Resultados com printf e formato %.1f
        System.out.println("\n--- Resultados ---");
        System.out.printf("1º Bimestre: %.1f%n", m1b);
        System.out.printf("2º Bimestre: %.1f%n", m2b);
        System.out.printf("1º Semestre: %.1f%n", m1s);
        System.out.printf("3º Bimestre: %.1f%n", m3b);
        System.out.printf("4º Bimestre: %.1f%n", m4b);
        System.out.printf("2º Semestre: %.1f%n", m2s);
        System.out.println("------------------");
        System.out.printf("Média Final: %.1f%n", mF);
    }
}