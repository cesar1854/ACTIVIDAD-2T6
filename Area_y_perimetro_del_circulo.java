import java.util.Scanner;

public class Area_y_perimetro_del_circulo {

    // Función que calcula el área
    public static double area(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }

    // Función que calcula el perímetro
    public static double perimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el radio del círculo: ");
        double radio = scanner.nextDouble();

        double areaCirculo = area(radio);
        double perimetroCirculo = perimetro(radio);

        System.out.println("El área del círculo es: " + areaCirculo);
        System.out.println("El perímetro del círculo es: " + perimetroCirculo);

        scanner.close();
    }
}
