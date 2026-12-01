import java.util.Random;

public class Grid {
    private int width, height;
    private boolean[][] grid;


    /*
     * Inicializa la matriz con booleanos
     * se recibe el parametro de initiaslState
     * Si initialState es "rnd" la cuadrícula se llena aleatoriamente con valores T o F
     * divide la cadena usando # separando cada fila en rows[]
     * convierte los caracteres '1' en true y '0' en false, asignándolos a la matriz grid[][].
     *
     */

    public Grid(int width, int height, String initialState) {
        this.width = width;
        this.height = height;
        this.grid = new boolean[height][width];
        initializeGrid(initialState);
    }

    private void initializeGrid(String initialState) {
        if (initialState.equals("rnd")) {
            Random rand = new Random();
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    grid[i][j] = rand.nextBoolean(); //llena con valores T o F random
                }
            }
        } else {
            String[] rows = initialState.split("#");
            for (int i = 0; i < Math.min(rows.length, height); i++) {
                for (int j = 0; j < Math.min(rows[i].length(), width); j++) {
                    grid[i][j] = rows[i].charAt(j) == '1';
                }
            }
        }
    }

    public void nextGeneration(Neighborhood neighborhood) {
        boolean[][] newGrid = new boolean[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int neighbors = neighborhood.countNeighbors(grid, i, j, width, height);

                if (grid[i][j]) {
                    newGrid[i][j] = (neighbors == 2 || neighbors == 3);
                } else {
                    newGrid[i][j] = (neighbors == 3);
                }
            }
        }
        grid = newGrid;
    }

    public void printGrid() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(grid[i][j] ? "x " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}