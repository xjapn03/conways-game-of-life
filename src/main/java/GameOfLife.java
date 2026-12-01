public class GameOfLife {
    public static void main(String[] args) {
        System.out.println("---- Bienvenido al Juego de la Vida ----");
        System.out.println("Parametros ingresados:");

        /*
         *
         * recorre y divide con split y selecciona despues de '='
         * verificar si son validos
         * variable = (condición) ? valorSiVerdadero : valorSiFalso;
         * si algun parametro es invalido terminar la ejecucion
         * convertir valores después de validarlos
         * metodos para validacion
         * try catch para tiempo de generacion
         *
         */

        String w = "[No presente]";
        String h = "[No presente]";
        String g = "[No presente]";
        String s = "[No presente]";
        String p = "[No presente]";
        String n = "[No presente]";

        for (String arg : args) {
            String[] param = arg.split("=");
            if (param.length != 2) continue;
            String key = param[0];
            String value = param[1];

            switch (key) {
                case "w":
                    w = isValidWidth(value) ? value : "[Invalido]";
                    break;
                case "h":
                    h = isValidHeight(value) ? value : "[Invalido]";
                    break;
                case "g":
                    g = isValidGenerations(value) ? value : "[Invalido]";
                    break;
                case "s":
                    s = isValidSpeed(value) ? value : "[Invalido]";
                    break;
                case "p":
                    p = isValidPopulation(value) ? value : "[Invalido]";
                    break;
                case "n":
                    n = isValidNeighborhood(value) ? value : "[Invalido]";
                    break;
            }
        }

        System.out.println("width = [" + w + "]");
        System.out.println("height = [" + h + "]");
        System.out.println("generations = [" + g + "]");
        System.out.println("speed = [" + s + "]");
        System.out.println("population = [" + p + "]");
        System.out.println("vecindario = [" + n + "]");

        if (w.equals("[Invalido]") || h.equals("[Invalido]") || g.equals("[Invalido]") ||
                s.equals("[Invalido]") || p.equals("[Invalido]") || n.equals("[Invalido]")) {
            System.out.println("Error: Uno o mas parametros son invalidos. Verifique la entrada.");
            return;
        }

        int width = Integer.parseInt(w);
        int height = Integer.parseInt(h);
        int generations = Integer.parseInt(g);
        int speed = Integer.parseInt(s);
        int neighborhoodType = Integer.parseInt(n);

        // inicializar el grid y vecindario
        Grid grid = new Grid(width, height, p);
        Neighborhood neighborhood = new Neighborhood(neighborhoodType);

        for (int i = 0; generations == 0 || i < generations; i++) {
            grid.printGrid();
            grid.nextGeneration(neighborhood);
            try {
                Thread.sleep(speed);  //esperar segun s
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean isValidWidth(String value) {
        return value.matches("10|20|40|80");
    }

    private static boolean isValidHeight(String value) {
        return value.matches("10|20|40");
    }

    private static boolean isValidGenerations(String value) {
        return value.matches("[0-9]+") && Integer.parseInt(value) >= 0;
    }

    private static boolean isValidSpeed(String value) {
        return value.matches("[0-9]+") && Integer.parseInt(value) >= 250 && Integer.parseInt(value) <= 1000;
    }

    private static boolean isValidPopulation(String value) {
        return value.equals("rnd") || value.matches("[01#]+");
    }

    private static boolean isValidNeighborhood(String value) {
        return value.matches("[1-5]");
    }
}
