import java.util.Scanner;
import java.util.Random;
/**
public class MetodluTexmin {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        int heYox;
        System.out.println("Ayarlara girmek isteyirsinizse 1 yazin");
        System.out.println("Oyuna baslamaq isteyirsinizse 2 yazin(10 sansiniz var ve random" +
                " eded 1 ve 100 arasindadi)");
        MetodluTexmin t2 = new MetodluTexmin();
        int input;
        heYox = scan.nextInt();
        int sans = t2.sanslar(10);
        if (heYox==1) {
            System.out.println("Araliqlar : ");
            System.out.print("0 ve ... : ");
            t2.random(rand.nextInt(t2.Araliq(scan.nextInt())));
            System.out.print("Şanlarınız : ");
            t2.sanslar(scan.nextInt());
            int r =
        } else  {
            sans = t2.sanslar(10);
            int r = t2.random(t2.Araliq(100));

        }
        int r =
        for (int i = 0;i != sans;i++) {
            System.out.print("\nTexmin edin : ");
            input = scan.nextInt();
            if (input == t2.random()) {
                System.out.println("Tapdiz! halaldi :)");
                break;
            } else if (input > r) {
                System.out.println("Asagi");
            } else {
                System.out.println("Yuxari");
            }

            if (i == t2.sanslar()) {
                System.out.println("Uduzduz ):");
                break;
            }
        }
    }

    int random (int rando) {
        return rando;
    }

    int Araliq (int araliq) {
        return araliq;
    }

    public int sanslar (int sans) {
        return sans;
    }

}**/
