
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);     

     System.out.println("Lado A: ");
     double ladoA = scan.nextDouble();

     System.out.println("Lado B: ");
     double ladoB = scan.nextDouble();

     System.out.println("Lado C: ");
     double ladoC = scan.nextDouble();

         if (ladoA == ladoB && ladoB == ladoC && ladoA == ladoC) {
            System.out.println("Triângulo equilátero.");           
         }
         else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC) {
            System.out.println("Triângulo isóceles.");

         } else {
            System.out.println("Triângulo escaleno.");

        } scan.close();        
    }
}
