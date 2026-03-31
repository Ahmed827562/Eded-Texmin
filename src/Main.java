import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);
        System.out.println("Ayarlara girmek isteyirsinizse 1 yazin");
        System.out.println("Oyuna baslamaq isteyirsinizse 2 yazin(10 sansiniz var ve random" +
                " eded 1 ve 100 arasindadi)");
        int input,ayar,randomeded = rand.nextInt(100),araliq;
        int sans=10;
        ayar = scan.nextInt();
        int i =0;
        if (ayar == 1) {
            System.out.println("Ayarlardasiz.");
            System.out.println("Şansları ayarlayırsız.");
            System.out.print("Şanlarınız : ");
            sans = scan.nextInt();
            System.out.println("Random eded hansi araliqlarda olsun?");
            System.out.println("Araliqlar : ");
            System.out.print("0 ve ... : ");
            araliq = scan.nextInt();
            randomeded = rand.nextInt(araliq);
            while (i != sans) {
                System.out.print("\nTexmin edin : ");
                input = scan.nextInt();
                if (input == randomeded) {
                    System.out.println("Tapdiz! halaldi :)");
                    break;
                } else if (input > randomeded) {
                    System.out.println("Asagi");
                } else {
                    System.out.println("Yuxari");
                }
                i++;
                if (i == sans) {
                    System.out.println("Uduzduz ):");
                    break;
                }
            }

        } else if (ayar == 2) {

            while (i != sans) {
                System.out.print("\nTexmin edin : ");
                input = scan.nextInt();
                if (input == randomeded) {
                    System.out.println("Tapdiz! halaldi :)");
                    break;
                } else if (input > randomeded) {
                    System.out.println("Asagi");
                } else {
                    System.out.println("Yuxari");
                }
                i++;
                if (i == sans) {
                    System.out.println("Uduzduz ):");
                    break;
                }
            }



        } else {
            System.out.println("Sehv girdiz!");
        }

    }


}