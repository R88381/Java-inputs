package Fundamentos;
public class operadores {
    public static void main(String[] args) {
        int sum1 = 100 + 100;
        int sum2 = sum1 + 100;
        int sum3 = sum2 + sum2;
        System.out.println(sum1);
        System.out.println(sum2);
        System.out.println(sum3);

        // Aritmeticos 
        int x = 5;
        int y = 5;
        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(x / y);
        System.out.println(x % y);
        System.out.println(++ x);
        System.out.println(-- x);

        // Asignación
        int a = 5;
        System.out.println(a += 5);
        System.out.println(a -= 5);
        System.out.println(a *= 10);
        System.out.println(a %= 1);
    }
}
