package es.fpsumma.dam1.coord;

import java.util.Random;

public class PositionGenerator {

    /**
     * Devuelve 20 posiciones únicas aleatorias dentro de [0..rows-1] x [0..cols-1],
     * excluyendo (0,0) y (rows-1, cols-1).
     */
    public static Position[] random20Positions(int rows, int cols) {
        return randomKPositions(rows, cols, 20);
    }

    /**
     * Versión general (por si luego quieres otro K).
     */
    public static Position[] randomKPositions(int rows, int cols, int k) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Dimensiones inválidas.");
        }
        int disponibles = rows * cols - 2; // quitamos las 2 prohibidas
        if (k > disponibles) {
            throw new IllegalArgumentException("No hay suficientes celdas libres para " + k + " posiciones.");
        }

        boolean[][] usado = new boolean[rows][cols];
        // Excluir prohibidas
        usado[0][0] = true;
        usado[rows - 1][cols - 1] = true;

        Position[] res = new Position[k];
        Random rnd = new Random(); // usa new Random(semilla) si quieres repetible

        int count = 0;
        while (count < k) {
            int r = rnd.nextInt(rows);
            int c = rnd.nextInt(cols);
            if (!usado[r][c]) {
                usado[r][c] = true;
                res[count++] = new Position(r, c);
            }
        }
        return res;
    }


}
