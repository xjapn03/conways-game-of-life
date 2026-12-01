public class Neighborhood {
    private int type;

    public Neighborhood(int type) {
        this.type = type;
    }

    /*
     * Switch con los 5 tipos de vecindario
     * patron personalizado
     * para contar los vecinos: nueva matriz que almacena los desplazamientos relativos para recorrer los vecinos segun el tipo de vecindario
     * Se recorre cada desplazamiento en la matriz, calculando las coordenadas del vecino que seria matriz[posicion]+x lo mismo con y.
     * verifica si el vecino está dentro de los límites de la cuadrícula
     *
     */

    public int countNeighbors(boolean[][] grid, int x, int y, int width, int height) {
        int[][] offsets;

        switch (type) {
            case 1: //vecindario de Von Neumann 4 vecinos: arriba abajo izquierda derecha
                offsets = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                break;
            case 2:
            case 3: //vecindario de Moore 8 vecinos diagonal incluido
                offsets = new int[][]{
                        {-1, -1}, {-1, 0}, {-1, 1},
                        {0, -1},         {0, 1},
                        {1, -1}, {1, 0}, {1, 1}
                };
                break;
            case 4: //vecindario Hexagonal 6 vecinos en patrón de panal de abeja
                if (x % 2 == 0) {
                    offsets = new int[][]{
                            {-1, 0}, {-1, 1},
                            {0, -1}, {0, 1},
                            {1, 0}, {1, 1}
                    };
                } else {
                    offsets = new int[][]{
                            {-1, -1}, {-1, 0},
                            {0, -1}, {0, 1},
                            {1, -1}, {1, 0}
                    };
                }
                break;
            case 5: //patron personalizado (Considera solo vecinos a dos posiciones de distancia)
                offsets = new int[][]{{-2, 0}, {2, 0}, {0, -2}, {0, 2}};
                break;
            default:
                offsets = new int[][]{
                        {-1, -1}, {-1, 0}, {-1, 1},
                        {0, -1},         {0, 1},
                        {1, -1}, {1, 0}, {1, 1}
                };
                break;
        }
        int count = 0;
        for (int[] offset : offsets) {
            int nx = x + offset[0], ny = y + offset[1]; //se calcula la posicion del vecino

            //verifica si la posición del vecino esta dentro de los limites de la cuadricula
            if (nx >= 0 && nx < grid.length && ny >= 0 && ny < grid[0].length && grid[nx][ny]) {
                count++;
            }
        }
        return count;

    }
}