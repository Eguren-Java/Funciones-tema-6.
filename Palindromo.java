import java.util.Scanner;

public class Palindromo {

    // Para verificar si la palabra es un palíndromo
    public static boolean esPalindromo(String texto) {
        // Pasamos todo a minúsculas para que no fallen 
        texto = texto.toLowerCase();
        
        String alReves = "";
        
        // Ciclo para voltear la palabra de atrás hacia adelante
        for (int i = texto.length() - 1; i >= 0; i--) {
            alReves = alReves + texto.charAt(i);
        }
        
        // Si la palabra original es igual a la palabra al revés, es palíndromo
        if (texto.equals(alReves)) {
            return true;
        } else {
            return false;
        }
    }

    // PROGRAMA PRINCIPAL 
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("--- VERIFICADOR DE PALÍNDROMOS ---");
        System.out.println("Ingrese una palabra o texto:");
        
        String entrada = teclado.nextLine();

        // Llamamos a la función mandándole con el  texto 
        boolean resultado = esPalindromo(entrada);

        // Que nos regresó la función para imprimir 
        if (resultado == true) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }
        
        System.out.println("----------------------------------");
    }
}