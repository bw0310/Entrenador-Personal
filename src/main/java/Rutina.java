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
        return ejercicios; // @todo MODIFICAR PARA DEVOLVER LOS EJERCICIOS DE LA RUTINA
    }

    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return estiramientos; // @todo MODIFICAR PARA DEVOLVER LOS ESTIRAMIENTOS DE LA RUTINA
    }

    public boolean agregarEjercicio(String ejercicio) {
        if (!ejerciciosCompletos()){
           ejercicios[numEjercicios]=ejercicio;
            numEjercicios += 1;
            return true;
        }
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
      else return false; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL EJERCICIO
    }

    public boolean agregarEstiramiento(String estiramiento) {
        if (!ejerciciosCompletos()){
            estiramientos[numEstiramientos]=estiramiento;
            numEstiramientos+= 1;
            return true;
        }
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
       else return false; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL ESTIRAMIENTO
    }

    public boolean ejerciciosCompletos() {
        // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS EJERCICIOS
        return numEjercicios<maxEjercicios;// Comprueba si la rutina tiene el máximo de ejercicios
    }

    public boolean estiramientosCompletos() {
        // Comprueba si la rutina tiene el máximo de estiramientos
        return numEstiramientos<maxEstiramientos; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS ESTIRAMIENTOS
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
        return null; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public String toRawString() {
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        return null; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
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
