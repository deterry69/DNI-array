import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] letras = {"T","R","W","A","G","M","Y","F","P","D","X","B","N","J","Z","S","Q","V","H","L","C","K","E"};
        System.out.println("Escribe tu DNI sin letra");
    Scanner sc = new Scanner(System.in);
    int dni = sc.nextInt();
    int resto = dni % letras.length;
    String letra = letras[resto];
        System.out.println("Tu DNI es: " + dni + letra);
    }
}