import java.util.Scanner;
import java.util.Random;
public class MetodluTexmin {
    Random rand = new Random();
    Scanner sc = new Scanner(System.in);
    int luckGame = 10;
    int numberRandom=100;
    int guess;
    int number;
    boolean gameEnd=false;

    public static void main(String[] args) {
        MetodluTexmin object = new MetodluTexmin();
        object.start();
    }

    public void start() {
        System.out.println("Başlamaq üçün - 1");
        System.out.println("Ayarlara girmək üçün - 2");
        int secim = sc.nextInt();
        if (secim == 1) startGame();
        else if (secim == 2) settings();
        else System.out.println("Səhv girdiz!");
    }

    public void settings() {
        System.out.print("Şansınız - ");
        this.luckGame = sc.nextInt();
        System.out.print("\nEded Hansi Araliqlarda Olsun = 1 - .. ");
        this.numberRandom = sc.nextInt();
        game();
    }

    public void startGame() {
        System.out.println("Şanslarınız = " + luckGame);
        System.out.println("Ədəd Aralıqınız = 1 - " + numberRandom);
        game();
    }

    public void game() {
        int number = rand.nextInt(numberRandom)+1;
        this.number = number;
        for(int i = 0;i < luckGame;i++) {
            System.out.print("\nTexmin : ");
            this.guess = sc.nextInt();
            check();
            if(gameEnd) break;
        }
        if (!gameEnd) {
            System.out.println("Uduzdunuz! Doğru ədəd = " + number);
        }

    }

    public void check() {
        if (guess==number) {System.out.println("Uddunuz!"); gameEnd=true;}
        else if (guess> number) {System.out.println("Aşağı");}
        else if (guess< number) {System.out.println("Yuxarı");}
    }
}