package Fundamentos;
public class conversión {
    public static void main(String[] args){
    //Conversión de tipos de datos
        
        //Implicito
        int numero = 10;
        double decimal = numero; // decimal = 10.0

        //Explicito
        double otroDecimal = 3.14;
        int otroNumero = (int) otroDecimal; // numero = 3
        System.out.println(numero);
        System.out.println(decimal);
        System.out.println(otroDecimal);
        System.out.println(otroNumero);

        //Casteo entre numeros y caracteres
        char letraA = 65; 
        int numeroA = letraA;
        int numeroB = 'B';
        System.out.println(letraA);
        System.out.println(numeroA);
        System.out.println(numeroB); 
    }
}
