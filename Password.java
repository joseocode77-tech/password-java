package ejercicios;

import java.util.Scanner;

public class Password {
    static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       boolean isValid = false;
       do {
           System.out.println("Ingrese una contraseña: ");
           String password = sc.nextLine();
           boolean correctLength = password.length() >= 10;
           /*boolean hasMayus = false;
           boolean hasMinus = false;
           boolean hasNumber = false;
           boolean hasSimbol = false;*/
           byte countMayus = 0;
           byte countMinus = 0;
           byte countNumber = 0;
           byte countSimbol = 0;
           for( int digit=0; digit<password.length(); digit++ ) {
               char c = password.charAt(digit);
               if( c >= 'a' && c <= 'z' ) countMinus++;

               if( c >= 'A' && c <= 'Z' ) countMayus++;

               if( c >= '0' && c <= '9' ) countNumber++;

               if(isSimbol(c)) countSimbol++;

               if (countMinus >=2 && countMayus >=2 && countNumber >=2 && countSimbol >= 2 && correctLength) break;

           }
           if (countMinus >=2 && countMayus >=2 && countNumber >=2 && countSimbol >= 2 && correctLength) isValid = true;

           if (isValid) System.out.println("Contraseña correcta");
           else {
               System.out.println("✗ Contraseña inválida. Debe tener:");
               if (!correctLength) System.out.println("  - Mínimo 10 caracteres");
               if (countMayus < 2) System.out.println("  - Debe tener al menos dos mayusculas, [ahora tienes: " +countMayus+"]");
               if (countMinus < 2) System.out.println("  - Debe tener al menos dos minusculas, [ahora tienes: " +countMinus+"]");
               if (countNumber < 2) System.out.println("  - Debe tener al menos dos numeros, [ahora tienes: " +countNumber+"]");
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