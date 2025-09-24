import java.util.Scanner;


public class Input {
 
    public static int scanInt(String message, Scanner scan) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(scan.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Valor Inválido! Digite um número inteiro.");
            }
        }
    }


    public static String scanString(String message, Scanner scan) {
        while (true) {
            System.out.print(message);
            String value = scan.nextLine();
            if (value == null) value = "";
            value = value.trim();
            if (value.isEmpty()) {
                System.out.println("Valor inválido! Não pode ficar em branco.");
            } else {
                return value;
            }
        }
    }
}
