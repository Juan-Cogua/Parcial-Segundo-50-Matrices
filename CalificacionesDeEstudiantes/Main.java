package CalificacionesDeEstudiantes;
import java.util.Scanner;
import java.util.Locale;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#0.00");

        final int ESTUD = 5;
        final int EVAL = 4;

        String[] names = new String[ESTUD];
        double[][] grades = new double[ESTUD][EVAL];

        System.out.println("== INGRESO DE NOTAS ==");
        for (int i = 0; i < ESTUD; i++) {
            System.out.print("Ingrese nombre del estudiante " + (i + 1) + ": ");
            names[i] = sc.nextLine().trim();
            for (int j = 0; j < EVAL; j++) {
                System.out.print("Ingrese la nota de " + names[i] + " en evaluación " + (j + 1) + ": ");
                while (!sc.hasNextDouble()) {
                    System.out.print("Valor inválido. Ingrese un número: ");
                    sc.next();
                }
                grades[i][j] = sc.nextDouble();
                sc.nextLine();
            }
            System.out.println();
        }


        double[] avgStudent = new double[ESTUD];
        int bestIdx = 0;
        for (int i = 0; i < ESTUD; i++) {
            double sum = 0;
            for (int j = 0; j < EVAL; j++) sum += grades[i][j];
            avgStudent[i] = sum / EVAL;
            if (avgStudent[i] > avgStudent[bestIdx]) bestIdx = i;
        }


        double[] avgEval = new double[EVAL];
        for (int j = 0; j < EVAL; j++) {
            double sum = 0;
            for (int i = 0; i < ESTUD; i++) sum += grades[i][j];
            avgEval[j] = sum / ESTUD;
        }


        System.out.println("\n== PROMEDIO POR ESTUDIANTE ==");
        for (int i = 0; i < ESTUD; i++) {
            System.out.println(names[i] + " -> " + df.format(avgStudent[i]));
        }

        System.out.println("\n== PROMEDIO POR EVALUACIÓN ==");
        for (int j = 0; j < EVAL; j++) {
            System.out.println("Evaluación " + (j + 1) + " -> " + df.format(avgEval[j]));
        }

        System.out.println("\n== MEJOR PROMEDIO ==");
        System.out.println(names[bestIdx] + " (" + df.format(avgStudent[bestIdx]) + ")");

        System.out.println("\n== RESULTADOS FINALES ==");
        System.out.printf("| %-15s", "Estudiante");
        for (int j = 0; j < EVAL; j++) System.out.printf("| Eval%-6d", j + 1);
        System.out.println("| Estado |");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < ESTUD; i++) {
            System.out.printf("| %-15s", names[i]);
            for (int j = 0; j < EVAL; j++) {
                System.out.printf("| %-7s", df.format(grades[i][j]));
            }
            String estado = avgStudent[i] >= 3.0 ? "Aprobado" : "Reprobado";
            System.out.printf("| %-7s|\n", estado);
        }

        sc.close();
    }
}