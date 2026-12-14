class CuentaBancaria{
    private static int saldo = 1000;

   public static synchronized void sacarDinero(String nombre,int importe){
    if(saldo<importe){
        System.out.println(nombre +" no puede sacar " + importe+ " no hay saldo");
    }else{
    System.out.println(nombre +" retira "+ importe);
    saldo-=importe;
    System.out.println("saldo actual "+ saldo);
    try{
    Thread.sleep(1000);

    }catch(InterruptedException e){
        System.out.println(e.getMessage());
    }
}

   }

   public static synchronized void IngresarDinero(String nombre,int importe){
    System.out.println(nombre +" ingresa "+ importe);
    saldo+=importe;
    System.out.println("saldo actual "+ saldo);
    try{
    Thread.sleep(1000);

    }catch(InterruptedException e){
        System.out.println(e.getMessage());
    }
   }
}
class HiloSacarDinero extends Thread {
private CuentaBancaria cuentaBancaria;
private String nombre;
private int cantidad;


public HiloSacarDinero(CuentaBancaria cuenta,String nombre,int cantidad){
    this.cuentaBancaria=cuenta;
    this.nombre=nombre;
    this.cantidad=cantidad;
}

public void run(){
    
    cuentaBancaria.sacarDinero(nombre,cantidad);
}

}
class HiloIngresarDinero extends Thread {

 private CuentaBancaria cuentaBancaria;
 private String nombre;
 private int cantidad;

 HiloIngresarDinero (CuentaBancaria cuenta, String nombre, int cantidad)
 {
    this.cuentaBancaria=cuenta;
    this.nombre=nombre;
    this.cantidad=cantidad;
 }
 public void run() {
    cuentaBancaria.IngresarDinero(nombre,cantidad);
 }
}
public class CajeroAutomático {

 public static void main(String[] args)
 {  
    CuentaBancaria cuenta= new CuentaBancaria();
    HiloIngresarDinero padre= new HiloIngresarDinero(cuenta, "padre", 200);
    HiloSacarDinero madre = new HiloSacarDinero(cuenta,"madre", 800 );
    HiloIngresarDinero hijo= new HiloIngresarDinero(cuenta, "hijo", 300);
    HiloSacarDinero hijo2 = new HiloSacarDinero(cuenta,"hijo2", 800 );
    HiloSacarDinero abuelo = new HiloSacarDinero(cuenta,"abuelo", 600 );

    padre.start();
    madre.start();
    hijo.start();
    hijo2.start();
    abuelo.start();

 }
}


