package ejercicios;

import java.util.Scanner;

public class Password {
    static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       boolean isValid = false;
       do {
           System.out.println("Ingrese una contraseña: ");
           String password = sc.nextLine();
           boolean correctLength = password.length() >= 8;
           boolean hasMayus = false;
           boolean hasMinus = false;
           boolean hasNumber = false;
           //boolean hasSimbol = false;
           byte countSimbol = 0;
           for( int digit=0; digit<password.length(); digit++ ) {
               char c = password.charAt(digit);
               if( c >= 'a' && c <= 'z' ) hasMinus = true;

               if( c >= 'A' && c <= 'Z' ) hasMayus = true;

               if( c >= '0' && c <= '9' ) hasNumber = true;

               if(isSimbol(c)) countSimbol++;

               if (hasMayus && hasMinus && hasNumber && correctLength && countSimbol >= 2) break;

           }
           if (hasMayus && hasMinus && hasNumber && correctLength && countSimbol >=2 ) isValid = true;

           if (isValid) System.out.println("Contraseña correcta");
           else {
               System.out.println("✗ Contraseña inválida. Debe tener:");
               if (!correctLength) System.out.println("  - Mínimo 8 caracteres");
               if (!hasMayus) System.out.println("  - Al menos una mayúscula");
               if (!hasMinus) System.out.println("  - Al menos una minúscula");
               if (!hasNumber) System.out.println("  - Al menos un número");
               if (countSimbol < 2) System.out.println("  - Debe tener al menos dos simbolos, [ahora tienes: " +countSimbol+"]");
               System.out.println();
           }
       }while (!isValid);
       sc.close();
    }
    public static boolean isSimbol(char c) {
        String simbol = "!@#$%^&*()-_+=[]{}|;:',.<>?/~`";
        for (int i = 0; i < simbol.length(); i++) {
            if (c == simbol.charAt(i)) return true;
        }
        return false;
    }
}