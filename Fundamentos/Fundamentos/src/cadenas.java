package Fundamentos;
public class cadenas {
    public static void main(String[] args) {
        
        // Cadena de caracteres
        String nombre = "Java";
        System.out.println(nombre);

        // Funcionalidades de String
        System.out.println(nombre.length());
        System.out.println(nombre.toUpperCase());
        System.out.println(nombre.toLowerCase());

        // Caracteres especiales
        String texto = "La presentación se llama \"Fundamentos\"";
        System.out.println(texto);

        // Concatenación de cadenas
        String apellido ="Script";
        String nombre_completo = nombre + apellido;
        System.out.println(nombre_completo);
       
        }
    }
