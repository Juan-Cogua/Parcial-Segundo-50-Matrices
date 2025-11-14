package RegistroDeHospital;

import java.util.Scanner;

public class Main {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int PISOS = 3;
        final int HABITACIONES = 6;
        int[][] camas = new int[PISOS][HABITACIONES];

        System.out.println("== INGRESO DE INFORMACIÓN DE CAMAS ==");
        for (int p = 0; p < PISOS; p++) {
            System.out.println("-- Piso " + (p + 1) + " --");
            for (int h = 0; h < HABITACIONES; h++) {
                int val = -1;
                while (val != 0 && val != 1) {
                    System.out.print("Habitación " + (h + 1) + " (0=Disponible,1=Ocupada): ");
                    if (sc.hasNextInt()) {
                        val = sc.nextInt();
                        if (val != 0 && val != 1) System.out.println("Ingrese 0 ó 1.");
                    } else {
                        sc.next(); 
                        System.out.println("Entrada inválida, intente de nuevo.");
                    }
                }
                camas[p][h] = val;
            }
        }

        System.out.println("\n== MAPA DE CAMAS ==");
        System.out.println("0 = Disponible   1 = Ocupada");
        for (int p = 0; p < PISOS; p++) {
            System.out.print("Piso " + (p + 1) + ": ");
            for (int h = 0; h < HABITACIONES; h++) {
                System.out.print((camas[p][h] == 0 ? " SI " : " NO "));
            }
            System.out.println();
        }

        int totalDisponibles = 0;
        int[] disponiblesPorPiso = new int[PISOS];
        for (int p = 0; p < PISOS; p++) {
            for (int h = 0; h < HABITACIONES; h++) {
                if (camas[p][h] == 0) {
                    totalDisponibles++;
                    disponiblesPorPiso[p]++;
                }
            }
        }

        System.out.println("\nTotal camas disponibles en el hospital: " + totalDisponibles);
        for (int p = 0; p < PISOS; p++) {
            System.out.println("Total camas disponibles Piso " + (p + 1) + ": " + disponiblesPorPiso[p]);
        }
        
        int pisoMejor = 0;
        for (int p = 1; p < PISOS; p++) {
            if (disponiblesPorPiso[p] > disponiblesPorPiso[pisoMejor]) pisoMejor = p;
        }
        System.out.println("Piso con mayor disponibilidad: Piso " + (pisoMejor + 1));

        System.out.println("\n== BÚSQUEDA DE CAMA ==");
        while (true) {
            System.out.print("Ingrese el piso (1-3) para buscar o 0 para continuar: ");
            int p = sc.nextInt();
            if (p == 0) break;
            if (p < 1 || p > PISOS) { System.out.println("Piso invalido."); continue; }
            System.out.print("Ingrese la habitación (1-6): ");
            int h = sc.nextInt();
            if (h < 1 || h > HABITACIONES) { System.out.println("Habitación invalida."); continue; }
            System.out.println("Resultado: La cama " + (camas[p - 1][h - 1] == 0 ? " SI DISPONIBLE" : " NO OCUPADA"));
        }

        System.out.println("\n== ACTUALIZAR CAMA ==");
        System.out.print("Ingrese piso para actualizar (1-3) o 0 para omitir: ");
        int pisoAct = sc.nextInt();
        if (pisoAct >= 1 && pisoAct <= PISOS) {
            System.out.print("Ingrese habitación (1-6): ");
            int habAct = sc.nextInt();
            if (habAct >= 1 && habAct <= HABITACIONES) {
                System.out.print("Ingrese nueva ocupación (0=Disponible,1=Ocupada): ");
                int nuevo = sc.nextInt();
                if (nuevo == 0 || nuevo == 1) {
                    camas[pisoAct - 1][habAct - 1] = nuevo;
                    System.out.println("Actualizado correctamente.");
                    System.out.print("Nuevo estado: Piso " + pisoAct + " = ");
                    for (int h = 0; h < HABITACIONES; h++) System.out.print((camas[pisoAct - 1][h] == 0 ? " SI " : " NO "));
                    System.out.println();
                } else {
                    System.out.println("Valor invalido. Operación cancelada.");
                }
            } else {
                System.out.println("Habitación invalida. Operación cancelada.");
            }
        } else {
            System.out.println("Operación de actualización omitida.");
        }

        sc.close();
    }
}
