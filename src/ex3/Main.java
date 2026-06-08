package ex3;

import ex3.entities.ContoCorrente;
import ex3.entities.ContoOnLine;
import ex3.exceptions.BancaException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContoCorrente cc = new ContoCorrente("Mario Rossi", 100);
        ContoOnLine col = new ContoOnLine("Luca Bianchi", 200, 50);

        while (true) {

            System.out.println("quanto vuoi prelevare dal ContoCorrente?");
            double x = Double.parseDouble(scanner.nextLine());

            try {
                cc.preleva(x);

                System.out.println("saldo ContoCorrente: " + cc.restituisciSaldo());
            } catch (BancaException err) {
                System.out.println("errore ContoCorrente: " + err.getMessage());
                break;
            }

            System.out.println("quanto vuoi prelevare dal ContoOnLine?");
            double y = Double.parseDouble(scanner.nextLine());

            try {
                col.preleva(y);
                col.stampaSaldo();
                System.out.println("saldo ContoOnLine: " + col.restituisciSaldo());
            } catch (BancaException err) {
                System.out.println("errore ContoOnLine: " + err.getMessage());
                break;
            }
        }


    }
}
