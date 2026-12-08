public class Main {
    public static void main(String[] args) {
        String uso = "Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> "
                + "<maxRutinasEnCatalogo> [archivoRutinas]";
        boolean argumentosValidos = args != null && (args.length == 3 || args.length == 4);
        int maxEjercicios = 0;
        int maxEstiramientos = 0;
        int maxRutinas = 0;

        if (argumentosValidos) {
            try {
                maxEjercicios = Integer.parseInt(args[0]);
                maxEstiramientos = Integer.parseInt(args[1]);
                maxRutinas = Integer.parseInt(args[2]);

                if (maxEjercicios < 0 || maxEstiramientos < 0 || maxRutinas < 0) {
                    argumentosValidos = false;
                }
            } catch (NumberFormatException e) {
                argumentosValidos = false;
            }
        }

        if (!argumentosValidos) {
            System.out.println(uso);
        } else {
            try {
                if (args.length == 3) {
                    new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas).iniciar();
                } else {
                    new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas, args[3]).iniciar();
                }
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
    }
}
