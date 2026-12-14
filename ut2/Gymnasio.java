class SalaEntrenamiento{
    private int aforomax;
    private String nombre;
    private int aforoActual;

    public SalaEntrenamiento(String nombre){
        this.nombre=nombre;
        aforoActual=0;
        aforomax=5;
    }

    public synchronized void salirSala(Cliente cliente){
        
            aforoActual-=1;
            System.out.println(cliente.getNombre()+" salio de la sala");
            notifyAll();
    
    
    }

    public synchronized void entrarSala(Cliente cliente){
        while(aforoActual==aforomax){
            System.out.println(cliente.getNombre()+" esta en espera");
            try{
            wait();
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
            System.out.println(cliente.getNombre()+" entro en la sala");
            aforoActual+=1;
        }
}





class Cliente extends Thread{
    private String nombre;
    private SalaEntrenamiento sala;
     public Cliente(String nombre, SalaEntrenamiento sala){
        this.nombre=nombre;
        this.sala=sala;
     }

     public void run(){
        sala.entrarSala(this);
        try{
            Thread.sleep(10000);
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
        sala.salirSala(this);
        
     }


     public String getNombre() {
         return nombre;
     }
     public void setNombre(String nombre) {
         this.nombre = nombre;
     }
   
}

public class Gymnasio{
    public static void main(String[] args) {
        SalaEntrenamiento sala= new SalaEntrenamiento("pesas");
        Cliente[] clientes= new Cliente[20];
        for(int i=0;i<=19;i++){
            clientes[i]=new Cliente("cliente"+(i+1),sala);
            clientes[i].start();
        }
        for (Cliente c : clientes){
            try{
                c.join();
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println("no hay mas gente para entrenar");
    }
}
