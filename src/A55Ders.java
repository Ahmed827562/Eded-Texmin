import java.util.Scanner;
import java.util.Random;

public class A55Ders {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        int texm,random,can=5;
        random = rand.nextInt(100);
        System.out.println(random);
        for(int i=0;i!=can;i++) {
            texm = scan.nextInt();
            if (texm == random) {
                System.out.println("Tapdiz! Halaldi");
                break;
            } else if (texm > random) {
                System.out.println("Asagi");
            } else {
                System.out.println("Yuxari");
            }
            if (texm != random) {
                System.out.println("Yanlisdir!");
            }
            if ((can-i-1) == 0) {
                System.out.println("Uduzduz! :(");
                break;
            }
            System.out.println("Qalan caniviz : " + (can-i-1));




        }








    }
}
