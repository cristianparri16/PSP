public class HiloParImparEjecutar {

    public static void main(String[] args) {
        Thread hilopar = new Thread(new HiloParImpar(1, "xx"));
        Thread hiloImpar = new Thread(new HiloParImpar(2, "yy"));
        try {
            hiloImpar.start();
            hiloImpar.join();
            hilopar.start();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
