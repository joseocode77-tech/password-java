package ejercicios;

import java.time.LocalTime;
import java.util.Scanner;

public class CuartoEjercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //boolean continuar;

        while (true){
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar hora");
            System.out.println("0. Salir");

            byte option = scanner.nextByte();

            switch (option) {
                case 1:
                    System.out.println("¡Hola!");
                    break;
                case 2:
                    System.out.println(LocalTime.now());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Debe ingresar un numero valido");
                    break;

            }
        }
        /*do {
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar hora");
            System.out.println("0. Salir");

            byte option = scanner.nextByte();

            continuar = option != 0;


            switch (option) {
                case 1:
                    System.out.println("¡Hola!");
                    break;
                case 2:
                    System.out.println(LocalTime.now());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Debe ingresar un numero valido");
                    break;
            }

        } while (continuar);*/
    }
}
