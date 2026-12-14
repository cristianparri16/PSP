class Caja {
    private  boolean disponible=true;
    private String nombre;

    public Caja(String nombre){
        this.nombre=nombre;
    }

   
    public void ocupar(boolean disponible){
        this.disponible=disponible;
    }
    public void liberar(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public boolean getDisponible() {
        return disponible;
    }

    }



    class Supermercado{

        private Caja[] cajas;

        public Supermercado(){
            this.cajas=new Caja[3];
            cajas[0]=new Caja("Caja 1");
            cajas[1]=new Caja("Caja 2");
            cajas[2]=new Caja("Caja 3");
        }

        public synchronized  Caja ocuparCaja(Cliente cliente){
            while(true){
            for(int i = 0;i<cajas.length;i++){
                if(cajas[i].getDisponible()==true){
                    cajas[i].ocupar(false);
                    System.out.println(cajas[i].getNombre() + " atendiendo al "+cliente.getNombre());
                    return cajas[i];
                }
            }
            try{
                System.out.println(cliente.getNombre()+ " entra en espera");
                wait();
               
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
            }
        }
        public synchronized void liberarCaja(Caja caja,Cliente cliente){
            caja.liberar(true);
            System.out.println("caja liberada por "+ cliente.getNombre());
            notifyAll();
        
        }
    }

    
    class Cliente extends Thread{
        private String nombre;
        private Supermercado supermercado;
        public Cliente(String nombre,Supermercado supermercado){
            this.nombre=nombre;
            this.supermercado=supermercado;
            
        }

        public void run(){
            Caja cajaOcupada =supermercado.ocuparCaja(this);
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
            supermercado.liberarCaja(cajaOcupada,this);
            
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }
    }

    public class Simulador{
        public static void main(String[] args) {
            Cliente[] clientes=new Cliente[15];
            Supermercado supermercado= new Supermercado();
            for (int i =0; i<=15;i++){
                clientes[i]= new Cliente("cliente"+(i+1),supermercado);
                clientes[i].start();
            }
            for (Cliente cliente: clientes){
                try{
                cliente.join();
                }catch(InterruptedException e){
                    System.out.println(e.getMessage());
                }
            }

            System.out.println("fin del servicio");
        }
    }
