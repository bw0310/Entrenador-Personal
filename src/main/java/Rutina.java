public class Rutina {
    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;
    private String[] ejercicios;
    private String[] estiramientos;
    private  int numEjercicios;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
     this.nombre=nombre;
     this.maxEjercicios=maxEjercicios;
     this.maxEstiramientos=maxEstiramientos;
        this.ejercicios = new String[maxEjercicios];      // array vacío de capacidad fija
        this.estiramientos = new String[maxEstiramientos];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;// Inicialización de la rutina
    }

    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE DE LA RUTINA
    }

    public String[] getEjercicios() {
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        String[] copia = new String[numEjercicios];
        for (int i = 0; i < numEjercicios; i++) {
            copia[i] = ejercicios[i];
        }
        return copia;
    }

    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        String[] copia = new String[numEstiramientos];
        for (int i = 0; i < numEstiramientos; i++) {
            copia[i] = estiramientos[i];
        }
        return copia;
    }

    public boolean agregarEjercicio(String ejercicio) {
        boolean agregado = false;
        if (ejerciciosCompletos()) {
            System.out.println("No se pueden añadir más ejercicios.");
        } else {
            ejercicios[numEjercicios] = ejercicio;
            numEjercicios++;
            agregado = true;
        }
        return agregado;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        boolean agregado = false;
        if (estiramientosCompletos()) {
            System.out.println("No se pueden añadir más estiramientos.");
        } else {
            estiramientos[numEstiramientos] = estiramiento;
            numEstiramientos++;
            agregado = true;
        }
        return agregado;
    }

    public boolean ejerciciosCompletos() {
        return numEjercicios >= maxEjercicios;
    }

    public boolean estiramientosCompletos() {
        // Comprueba si la rutina tiene el máximo de estiramientos
        return numEstiramientos >= maxEstiramientos;
    }

    public int numEjercicios() {
        // Devuelve el número de ejercicios de la rutina
        return numEjercicios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE EJERCICIOS
    }

    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return numEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ESTIRAMIENTOS
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:\n");
        for (int i = 0; i < numEjercicios; i++) {
            sb.append("- ").append(ejercicios[i]).append("\n");
        }
        sb.append("Estiramientos:\n");
        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(i + 1).append(". ").append(estiramientos[i]).append("\n");
        }
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        return sb.toString();
    }

    public String toRawString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");

        for (int i = 0; i < numEjercicios; i++) {
            sb.append(ejercicios[i]).append("\n");
        }

        sb.append("ESTIRAMIENTOS\n");

        for (int i = 0; i < numEstiramientos; i++) {
            sb.append(estiramientos[i]).append("\n");
        }

        sb.append("=====\n");
        return sb.toString();
    }


    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return maxEjercicios; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE EJERCICIOS
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return maxEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE ESTIRAMIENTOS
    }
}
