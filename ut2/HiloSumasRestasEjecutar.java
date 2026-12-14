class HiloSumasRestas implements Runnable{
private int numeroveces;
private static int numero = 1000;
private String operacion;

public HiloSumasRestas(int numeroveces,String operacion){
    this.numeroveces=numeroveces;
    this.operacion=operacion;


}

public static synchronized int incrementar (int numeroveces)
 {
    numero +=numeroveces;
    return numero;
 }
 public static synchronized int decrementar (int numeroveces)
 {
    numero -=numeroveces;
    return numero;
 }

 public void run() {
    if(operacion.equals("+")){
        System.out.println(incrementar(numeroveces));
        
    }else if(operacion.equals("-")){
        System.out.println(decrementar(numeroveces));
       
    }
 }

}
public class HiloSumasRestasEjecutar{
    public static void main(String[] args) {
        Thread hiloSuma1 = new Thread(new HiloSumasRestas(100,"+"));
        Thread hiloResta2 = new Thread(new HiloSumasRestas(200,"-"));
        Thread hiloSuma3 = new Thread(new HiloSumasRestas(1,"+"));
        Thread hiloResta4 = new Thread(new HiloSumasRestas(1,"-"));

        hiloSuma1.start();
        hiloResta2.start();
        hiloSuma3.start();
        hiloResta4.start();
    }   
}
