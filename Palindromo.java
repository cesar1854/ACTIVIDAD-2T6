import java.util.Scanner;
public class Palindromo{
public static boolean esPalindromo(String texto) {
    texto = texto.toLowerCase().replaceAll("\\s+", ""); 
    int inicio = 0;
    int fin = texto.length() - 1;

    while (inicio < fin) {
        if (texto.charAt(inicio) != texto.charAt(fin)) {
            return false;
        }
        inicio++;
        fin--;
    }
    return true;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese una palabra o frase: ");
    String texto = sc.nextLine();

    if (esPalindromo(texto)) {
        System.out.println("La palabra o frase es un palíndromo.");
    } else {
        System.out.println("La palabra o frase no es un palíndromo.");
    }
    sc.close();
}
}