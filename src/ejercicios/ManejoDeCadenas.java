package ejercicios;

import java.util.Scanner;

public class ManejoDeCadenas {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        String cadena1 = "death note";
        String CADENA2 = "DEATH NOTE";
        String cadena3 = "El lenguaje java";
        String cadena4 = new String("El lenguaje java");

        // Llamamos al metodo para imprimir
        imprimir(cadena1, CADENA2);

        // Imprimir el caracter la cadena 0 en la posicion 6
        char caracter = cadena1.charAt(6);
        System.out.println("Indice 6 de la cadena1: " + caracter);

        // Obtener la longitud de las cadenas e imprimir las longitudes
        System.out.println("Longitud de la cadena1: " + cadena1.length());
        System.out.println("Longitud de la CADENA2: "+ CADENA2.length());

        // Encontrar la primera ocurrencia del caracter 'e' con la cadena1
        System.out.println("La primera posicion de 'e' esta en: " + cadena1.indexOf('e'));

        // Encontrar la ultima ocurrencia del caracter 'e' con la CADENA2
        System.out.println("La ultima posicion de 'E' esta en: " + CADENA2.lastIndexOf('E'));

        // Convertir a mayusculas la cadena1
        System.out.println("cadena1 convertida a mayusculas: " + cadena1.toUpperCase());
        
        // Convertir a minusculas la CADENA2
        System.out.println("CADENA2 convertida a minusculas: " + CADENA2.toLowerCase());

        // Comparacion de contenido de la cadena1 y CADENA2 usando equals
        System.out.println("Comparacion de contenido entre cadena1 y CADENA2 (usando equals): " + cadena1.equals(CADENA2));

        // Comparacion de contenido entre la cadena1 y CADENA2 usando equalsIgnoreCase
        System.out.println("Comparacion de contenido entre cadena1 y CADENA2 (usando equalsIgnoreCase): " + 
                            cadena1.equalsIgnoreCase(CADENA2));
        
        // Concatenacion de cadena1 y CADENA2
        System.out.println("Concatenacion de cadenas: " + cadena1 + " " + CADENA2);

        // Pregunta si cadena1 contiene una subcadena (esta)
        System.out.println("Cadena1 contiene como sub cadena (esta) " + cadena1.contains("esta"));

        // Sub cadena de cadena1
        System.out.println("Sub cadena de la cadena1 (0-6): " + cadena1.substring(0, 6));

        // Reemplazar el primer caracter 'a' por 'i' en toda la cadena
        System.out.println("Reemplazo de caracter 'a' por 'i' en toda la cadena1: " + cadena1.replace('a', 'i'));

        // Comparar cadena3 y cadena4 pero usando .equals e ==
        System.out.println("Comparacion usando .equals: " + cadena3.equals(cadena4)); // porque compara el contenido
        System.out.println("Comparacion usando == " + (cadena3 == cadena4)); // porque compara la direccion de memoria

        // Igualar las cadenas
        cadena3 = cadena4;
        System.out.println("Comparacion usando == despues de igualar las cadenas: " + (cadena3 == cadena4));
        
        // Invertir palabra
        System.out.print("Ingrese una palabra: ");
        String palabra = consola.nextLine();

        String invertida = invertir(palabra);

        System.out.println("Palabra ingresada: " + palabra);
        System.out.println("Palabra invertida: " + invertida);

        // Frase sin espacios e invertida
        System.out.print("Ingrese una frase: ");
        String frase = consola.nextLine();

        // Eliminar espacios
        frase = frase.replace(" ", "");

        // Invertir
        String fraseInvertida = invertir(frase);

        System.out.println("Frase ingresada: " + frase);
        System.out.println("Frase invertida: " + fraseInvertida);

        // Contar vocales
        System.out.print("Ingrese una frase para contar las vocales: ");
        String fraseVocales = consola.nextLine();
        int cantidadVocales = contarVocales(fraseVocales);
        System.out.println("Numero de vocales: " + cantidadVocales);
        consola.close();
    }
    // Metodo para imprimir
    public static void imprimir(String cadena1, String cadena2){
        System.out.println(cadena1);
        System.out.println(cadena2);
    }
    // Metodo para invertir
    public static String invertir(String texto){
        String resultado = "";
        for (int i = texto.length() - 1; i >= 0; i--){
            resultado += texto.charAt(i);
        }
        return resultado;
    }
    // Metodo para contar las vocales
    public static int contarVocales(String texto){
        int contador = 0;
        for (int i = 0; i < texto.length(); i++){
            char c = texto.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                contador++;
            }
        }
        return contador;
    }
}
