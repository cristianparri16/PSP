class HiloParImpar implements Runnable {
    private int tipo;
    private String nombre;

    public HiloParImpar(int tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void run() {
        if (tipo == 1) {
            for (int i = 1; i <= 100; i++) {
                if (i % 2 == 0) {
                    System.out.println("hilo " + nombre + " generando numero par " + i);
                }
            }
        } else if (tipo == 2) {
            for (int i = 101; i <= 200; i++) {
                if (i % 2 != 0) {
                    System.out.println("hilo " + nombre + " generando numero impar " + i);
                }
            }
        }
    }
}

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
