/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcialno2;

import java.util.Scanner;

/**
 *
 * @author castillo
 */
public class serie2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opc;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("+++++++++++ Calculadora++++++++");
            System.out.println("1. (5a)*(3b)");
            System.out.println("2. a+b");
            System.out.println("3. (2a)*(2b)");
            System.out.println("4. Salir");
            opc = lector.nextInt();
            switch (opc) {
                case 1: {
                    opc1();
                    break;
                }
                case 2: {
                    opc2();
                    break;
                }
                case 3: {
                    opc3();
                    break;
                }
                case 4: {
                    break;
                }
                default: {
                    System.out.println("Revise operación");
                    break;
                }
            }
        } while (opc != 4);
    }

    public static void opc1() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            R[i] = 5 * A[i] + 3 * B[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc2() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }
        for (int i = 0; i < 3; i++) {
            R[i] = A[i] + B[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

    public static void opc3() {
        int[] A = new int[3];
        int[] B = new int[3];
        int[] R = new int[3];
        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese valores de A:");
        for (int i = 0; i < 3; i++) {
            A[i] = lector.nextInt();
        }
        System.out.println("Ingrese valores de B:");
        for (int i = 0; i < 3; i++) {
            B[i] = lector.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            R[i] = 2 * A[i] - 2 * B[i];
            System.out.print("|" + R[i] + "|");
        }
        System.out.println();
    }

}
