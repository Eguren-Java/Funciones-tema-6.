import java.util.Scanner;

public class Verificar_Edad {

    // Para validar si puede votar
    public static boolean esElegibleParaVotar(int edad) {
        // En México y la mayoría de lugares, se vota a partir de los 18 años
        if (edad >= 18) {
            return true;
        } else {
            return false;
        }
    }

    // PROGRAMA PRINCIPAL 
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("VERIFICADOR DE ELECCIÓN ");
        System.out.println("Por favor, ingrese su edad:");
        
        int edadUsuario = teclado.nextInt();

        // Llamamos a la función mandándole la edad
        boolean puedeVotar = esElegibleParaVotar(edadUsuario);

        // Mostramos el  resultado
        if (puedeVotar == true) {
            System.out.println("La persona es elegible para votar.");
        } else {
            System.out.println("La persona NO es elegible para votar.");
        }
        
        System.out.println("--------------------------------");
    }
}