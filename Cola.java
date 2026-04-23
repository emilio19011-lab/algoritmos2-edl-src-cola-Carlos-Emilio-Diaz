public class Cola {

    private String[] datos;
    private int frente, fin;

    public Cola(int tamaño) {
        datos = new String[tamaño];
        frente = 0;
        fin = 0;
    }

    public void enqueue(String x) {
        datos[fin++] = x;
    }

    public String dequeue() {
        return datos[frente++];
    }

    public void mostrar() {
        for (int i = frente; i < fin; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }
}