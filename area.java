package Area;

import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner escribir = new Scanner(System.in);
        final double PI = 3.14159 ;
        System.out.print("ingrese el radio:");
        double radio = escribir.nextDouble();

        double area = PI * radio * radio;

        System.out.print("El area del circulo es"+ area);

    }
    
}
