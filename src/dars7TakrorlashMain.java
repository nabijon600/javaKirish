import java.util.Random;
import java.util.Scanner;

public class dars7TakrorlashMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Kompyuter tasodifiy son o‘ylaydi (1–100)
        int secret = rand.nextInt(100) + 1;

        int urinish = 0; // foydalanuvchi necha marta taxmin qilganini sanaydi

        System.out.println("=== Guess The Number o‘yini ===");
        System.out.println("Men 1 dan 100 gacha son o‘yladim. Topib ko‘ring!");

        while (true) {

            System.out.print("Taxminingizni kiriting: ");
            int t = sc.nextInt();   // foydalanuvchi taxmini

            urinish++;  // har taxmin birga oshadi

            // Foydalanuvchi topdimi → tekshiramiz
            if (t == secret) {
                System.out.println("🎉 Tabriklayman! Siz sonni topdingiz!");
                System.out.println("Siz " + urinish + " ta urinishda topdingiz.");
                break; // siklni to‘xtatadi
            }

            // Katta yoki kichikligi bo‘yicha maslahat beramiz
            if (t > secret) {
                System.out.println("Juda katta son kiritdingiz! Yana urinib ko‘ring.");
            } else {
                System.out.println("Juda kichik son kiritdingiz! Yana urinib ko‘ring.");
            }
        }

        System.out.println("=== O‘yin tugadi ===");
    }
}
