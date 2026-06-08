package ex2;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("inserisci i km percorsi ");
//        int km =  Integer.parseInt(scanner.nextLine());
//        System.out.println("inserisci i litri consumati");
//        int litri =  Integer.parseInt(scanner.nextLine());
//        try {
//            double result = km/litri;
//            System.out.println("hai percorso "+result+" km/litri");
//        }catch (Exception err){
//            System.out.println("errore: non puoi dividere per zero");
//        }

//        con int genera ArithmeticException quindi entra nel catch invece con il double no
//        per java quindi il double diviso zero fa infinity on da errore quindi il catch non verra mai eseguito

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("inserisci i km percorsi ");
//        double km = Double.parseDouble(scanner.nextLine());
//        System.out.println("inserisci i litri consumati");
//        double litri = Double.parseDouble(scanner.nextLine());
//        try {
//            double result = km/litri;
//            System.out.println("hai percorso "+result+" km/litri");
//        }catch (Exception err){
//            System.out.println("errore: non puoi dividere per zero");
//        }

//        il double con if

                Scanner scanner = new Scanner(System.in);
                System.out.println("inserisci i km percorsi:");
                double km = Double.parseDouble(scanner.nextLine());
                System.out.println("inserisci i litri consumati:");
                double litri = Double.parseDouble(scanner.nextLine());
                if (litri == 0) {
                    System.out.println("errore: non puoi dividere per zero");
                } else {
                    double result = km / litri;
                    System.out.println("hai percorso " + result + " km/litro");
                }
                scanner.close();
            }
        }



