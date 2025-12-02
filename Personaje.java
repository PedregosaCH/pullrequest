import java.util.Scanner;

public class Personaje {
    private String nom;
    private int dinero;
    public Scanner sc = new Scanner(System.in);

    public Personaje(String nom, int dinero) {

        this.nom = nom;
        this.dinero = dinero;
    }

    public void mostrarInfo() {

        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public void gastarDinero(){

        System.out.println("cuanto dinero quieres gastar?");
        int dineroGastar = sc.nextInt();
        dinero -= dineroGastar;
    }

    public static void main(String[] args) {
        
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();
        jugador.gastarDinero();
        jugador.mostrarInfo();
     
    }

}
