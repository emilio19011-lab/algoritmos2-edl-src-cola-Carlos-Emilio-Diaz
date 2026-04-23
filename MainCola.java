public class MainCola {
    public static void main(String[] args) {

        Cola cola = new Cola(10);

        cola.enqueue("Cliente 1");
        cola.enqueue("Cliente 2");
        cola.enqueue("Cliente 3");
        cola.enqueue("Cliente 4");
        cola.enqueue("Cliente 5");
        cola.enqueue("Cliente 6");
        cola.enqueue("Cliente 7");
        cola.enqueue("Cliente 8");

        System.out.println("Fila: Banco Agrario Yopal");
        cola.mostrar();

        System.out.println("Atendiendo a: " + cola.dequeue());

        System.out.println("Fila actual:");
        cola.mostrar();
    }
}