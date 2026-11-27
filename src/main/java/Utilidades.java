import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);// Muestra un mensaje y lee una cadena (línea completa) por teclado
        return    teclado.nextLine(); // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int numero = minimo - 1;  // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);           // dentro: se repite en cada intento
            String linea = teclado.nextLine();   // siempre nextLine()
            try {
                numero = Integer.parseInt(linea.trim());
                valido = numero >= minimo && numero <= maximo;  // extremos incluidos
            } catch (NumberFormatException e) {
                valido = false;                  // no era entero: sin mensaje, a repetir
            }
        }
        return numero; //@todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }




    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {

        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        int pos = -1;
        while (pos == -1) {
            pos = diaSemanaAPosicion(leerCadena(teclado, mensaje));
        }
        return pos; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO



    }

    public static int diaSemanaAPosicion(String dia) {
        int pos = -1;
        if (dia != null && dia.length() == 1) {   // null y longitud primero
            switch (dia.toUpperCase()) {           // toUpperCase() acepta minúsculas
                case "L": pos = 0; break;
                case "M": pos = 1; break;
                case "X": pos = 2; break;
                case "J": pos = 3; break;
                case "V": pos = 4; break;
                case "S": pos = 5; break;
                case "D": pos = 6; break;
            }
        }

        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        return pos; // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String resultado = "Desconocido";           // valor por defecto si es inválido
        if (pos >= 0 && pos < dias.length) {
            resultado = dias[pos];
        }

        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        return resultado; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}
