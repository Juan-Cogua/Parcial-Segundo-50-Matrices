package Almacen6por6;

import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int FILAS = 6;
    private static final int COLS = 6;

    public static void main(String[] args) {
        int[][] almacen = new int[FILAS][COLS];
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        for (int r = 0; r < FILAS; r++) {
            for (int c = 0; c < COLS; c++) {
                almacen[r][c] = rnd.nextInt(4);
            }
        }

        System.out.println("== ALMACÉN 6x6 ==");
        System.out.println("Mapa visual:");
        for (int r = 0; r < FILAS; r++) {
            System.out.print("P" + (r + 1) + " -> ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(symbol(almacen[r][c]));
                if (c < COLS - 1) System.out.print(" ");
            }
            System.out.println();
        }

        int libres = 0, estandar = 0, fragil = 0, inflamable = 0;
        int[] porPasillo = new int[FILAS];
        int[] libresPorPasillo = new int[FILAS];
        for (int r = 0; r < FILAS; r++) {
            int totalFila = 0;
            for (int c = 0; c < COLS; c++) {
                int v = almacen[r][c];
                if (v == 0) { libres++; libresPorPasillo[r]++; }
                if (v == 1) { estandar++; totalFila++; }
                if (v == 2) { fragil++; totalFila++; }
                if (v == 3) { inflamable++; totalFila++; }
                if (v != 0) porPasillo[r]++;
            }
        }
        int ocupadas = FILAS * COLS - libres;
        double ocupacionPct = (ocupadas * 100.0) / (FILAS * COLS);

        System.out.println("\n== Estadísticas ==");
        System.out.println("Libres (.): " + libres);
        System.out.println("Estandar (E): " + estandar);
        System.out.println("Fragil (F): " + fragil);
        System.out.println("Inflamable (I): " + inflamable);
        System.out.printf("Ocupación: %.2f %%\n", ocupacionPct);

        int pasilloMasLibres = 0;
        for (int r = 1; r < FILAS; r++) if (libresPorPasillo[r] > libresPorPasillo[pasilloMasLibres]) pasilloMasLibres = r;
        System.out.println("\nPasillo con más espacios libres: Pasillo " + (pasilloMasLibres + 1) + " (tiene " + libresPorPasillo[pasilloMasLibres] + ")");

        System.out.println("\n== Riesgos detectados ==");
        List<String> riesgosMedios = detectarRiesgoMedio(almacen);
        List<String> riesgosAltos = detectarRiesgoAlto(almacen);
        List<String> riesgosMixtos = detectarRiesgoMixto(almacen);

        if (riesgosMedios.isEmpty() && riesgosAltos.isEmpty() && riesgosMixtos.isEmpty()) {
            System.out.println("No se detecto riesgo alto.");
        } else {
            if (!riesgosMedios.isEmpty()) {
                System.out.println("Riesgo medio: inflatables adyacentes en:");
                for (String s : riesgosMedios) System.out.println("  " + s);
            }
            if (!riesgosMixtos.isEmpty()) {
                System.out.println("Riesgo mixto: inflamable junto a fragil en:");
                for (String s : riesgosMixtos) System.out.println("  " + s);
            }
            if (!riesgosAltos.isEmpty()) {
                System.out.println("Riesgo alto: tres inflamables consecutivos en:");
                for (String s : riesgosAltos) System.out.println("  " + s);
            }
        }

        System.out.println("\n== Búsqueda de producto ==");
        System.out.print("Ingrese tipo a buscar (1=E,2=F,3=I) o 0 para omitir: ");
        int tipo = sc.nextInt();
        if (tipo >= 1 && tipo <= 3) {
            List<String> posiciones = new ArrayList<>();
            int[] porPasilloTipo = new int[FILAS];
            for (int r = 0; r < FILAS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (almacen[r][c] == tipo) {
                        posiciones.add("(" + (r + 1) + "," + (c + 1) + ")");
                        porPasilloTipo[r]++;
                    }
                }
            }
            System.out.println("\nSe encontraron " + posiciones.size() + (tipo==1? " estandar ": tipo==2? " fragiles.":" inflamables."));
            System.out.print("Posiciones (hasta 10): ");
            for (int i = 0; i < Math.min(10, posiciones.size()); i++) {
                if (i > 0) System.out.print(", ");
                System.out.print(posiciones.get(i));
            }
            System.out.println();
            int pasilloMayor = 0;
            for (int r = 1; r < FILAS; r++) if (porPasilloTipo[r] > porPasilloTipo[pasilloMayor]) pasilloMayor = r;
            System.out.println("Pasillo con mayor cantidad del producto buscado: Pasillo " + (pasilloMayor + 1));
        } else {
            System.out.println("Busqueda omitida.");
        }

        sc.close();
    }

    private static String symbol(int v) {
        switch (v) {
            case 0: return ".";
            case 1: return "E";
            case 2: return "F";
            case 3: return "I";
            default: return "?";
        }
    }

    // Riesgo medio
    private static List<String> detectarRiesgoMedio(int[][] m) {
        List<String> out = new ArrayList<>();
        int R = m.length, C = m[0].length;
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                if (m[r][c] == 3) {
                    if (r+1 < R && m[r+1][c] == 3) out.add("(" + (r+1) + "," + (c+1) + ")-(" + (r+2) + "," + (c+1) + ")");
                    if (c+1 < C && m[r][c+1] == 3) out.add("(" + (r+1) + "," + (c+1) + ")-(" + (r+1) + "," + (c+2) + ")");
                }
            }
        }
        return uniqueList(out);
    }

    // Riesgo alto
    private static List<String> detectarRiesgoAlto(int[][] m) {
        List<String> out = new ArrayList<>();
        int R = m.length, C = m[0].length;
        for (int r = 0; r < R; r++) {
            for (int c = 0; c <= C-3; c++) {
                if (m[r][c]==3 && m[r][c+1]==3 && m[r][c+2]==3) {
                    out.add("fila " + (r+1) + ": ("+(r+1)+","+(c+1)+")-("+(r+1)+","+(c+3)+")");
                }
            }
        }
        for (int c = 0; c < C; c++) {
            for (int r = 0; r <= R-3; r++) {
                if (m[r][c]==3 && m[r+1][c]==3 && m[r+2][c]==3) {
                    out.add("columna " + (c+1) + ": ("+(r+1)+","+(c+1)+")-("+(r+3)+","+(c+1)+")");
                }
            }
        }
        return uniqueList(out);
    }

    // Riesgo mixto
    private static List<String> detectarRiesgoMixto(int[][] m) {
        List<String> out = new ArrayList<>();
        int R = m.length, C = m[0].length;
        int[] dr = {-1,1,0,0}, dc = {0,0,-1,1};
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                if (m[r][c] == 3) {
                    for (int k = 0; k < 4; k++) {
                        int rr = r + dr[k], cc = c + dc[k];
                        if (rr >= 0 && rr < R && cc >= 0 && cc < C && m[rr][cc] == 2) {
                            out.add("inflamable (" + (r+1) + "," + (c+1) + ") junto a fragil (" + (rr+1) + "," + (cc+1) + ")");
                        }
                    }
                }
            }
        }
        return uniqueList(out);
    }

    private static List<String> uniqueList(List<String> in) {
        List<String> u = new ArrayList<>();
        for (String s : in) if (!u.contains(s)) u.add(s);
        return u;
    }
}
