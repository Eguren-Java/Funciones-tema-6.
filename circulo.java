import java.util.Scanner;

public class circulo {

    //Para calcular el área
    public static double calcularArea(double radio) {
        // Fórmula: Pi * radio * radio
        double area = 3.1416 * (radio * radio);
        return area;
    }

    // Para calcular el perímetro
    public static double calcularPerimetro(double radio) {
        // Fórmula: 2 * Pi * radio
        double perimetro = 2 * 3.1416 * radio;
        return perimetro;
    }

    // Programa.
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("CALCULADORA DE CÍRCULO ");
        System.out.println("Por favor, ingrese el radio del círculo:");
        
        double radioUsuario = teclado.nextDouble();

        // Llamamos a las funciones con el radio 
        double resultadoArea = calcularArea(radioUsuario);
        double resultadoPerimetro = calcularPerimetro(radioUsuario);

        //  resultados
        System.out.println("El área del círculo es: " + resultadoArea);
        System.out.println("El perímetro del círculo es: " + resultadoPerimetro);
        
        System.out.println("--------------------------------");
    }
}