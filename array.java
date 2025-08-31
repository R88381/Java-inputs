package Fundamentos;

import java.util.Scanner;

public class array {    
    public static void main(String[] args) {
    
        Scanner teclado = new Scanner (System.in);

        System.out.print("tu nombre ");
        String nombre = teclado.nextLine();
       
        System.out.print("tu apellido ");
        String apellido = teclado.nextLine();

        System.out.println("tu nombre completo es " + nombre + apellido );
    
        teclado.close();
    }
}

                    