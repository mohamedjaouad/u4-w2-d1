package ex1;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random randomNum = new Random();

        int[] num = new int[5];

        for (int i = 0; i < num.length; i++) {
            num[i] = randomNum.nextInt(1, 11);
        }

        System.out.println(Arrays.toString(num));

        int i;

        do {
            System.out.println("Inserisci la posizione da cambiare (1-5) oppure 0 per uscire:");
            i = Integer.parseInt(scanner.nextLine());

            if (i == 0) {
                System.out.println("Hai deciso di chiudere il programma.");
                break;
            }
            if (i < 1 || i > 5) {
                System.out.println("Errore: posizione non valida!");
                continue;
            }
            System.out.println("Inserisci il numero da inserire (1-10):");
            int value = Integer.parseInt(scanner.nextLine());
            if (value < 1 || value > 10) {
                System.out.println("Errore: il numero deve essere tra 1 e 10");
                continue;
            }
            num[i - 1] = value;

            System.out.println("il nuovo array modificato e :");
            System.out.println(Arrays.toString(num));

        } while (i != 0);

        scanner.close();
    }
}
