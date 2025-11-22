import java.util.ArrayList;

public class dars3ArifmetikMantiqiyMain {
    public static void main(String[] args) {
        System.out.println("____________________");
        System.out.println("_________1. ARIFMETIK OPERATORLAR___________");
        int a = 15;      // a o'zgaruvchisiga 15 berilyapti
        int b = 4;       // b o'zgaruvchisiga 4 berilyapti
        System.out.println(a + b);   // Qo'shish: 19
        System.out.println(a - b);   // Ayirish: 11
        System.out.println(a * b);   // Ko'paytirish: 60
        System.out.println(a / b);   // Bo'lish: 3 (butun bo'ladi)
        System.out.println(a % b);   // Qoldiq: 3

        System.out.println("_________2. MATEMATIK NATIJANI DOUBLE QILISH___________");
        double x = 15;
        double y = 4;
        System.out.println(x / y);  // 3.75

        System.out.println("_________3. ++ va -- operatorlari___________");
        int a1 = 10;
        a1++;   // a = a + 1 → 11
        a1--;   // a = a - 1 → 10
        System.out.println(a1);

        System.out.println("_________Misol 1: Taqqoslash operatorlari___________");
        int a2 = 10;
        int b2 = 20;
        System.out.println(a2 == b2);  // tengmi? false
        System.out.println(a2 != b2);  // teng emasmi? true
        System.out.println(a2 < b2);   // a kichikmi? true
        System.out.println(a2 > b2);   // a kattami? false

        System.out.println("_________Misol 2: Mantiqiy operatorlar (&&, ||, !)___________");
        boolean yosh = true;      // ha o'qiydi
        boolean hujjat = false;   // hujjati yo'q
        System.out.println(yosh && hujjat);  // AND → false
        System.out.println(yosh || hujjat);  // OR → true
        System.out.println(!yosh);           // NOT → false

        System.out.println("_________Misol 2: Mantiqiy operatorlar (&&, ||, !)___________");
        int a3 = 20;   // 1-son
        int b3 = 6;    // 2-son
        System.out.println("Qo'shish: " + (a3 + b3));     // 26
        System.out.println("Ayirish: " + (a3 - b3));      // 14
        System.out.println("Ko'paytirish: " + (a3 * b3)); // 120
        System.out.println("Bo'lish: " + (a3 / b3));      // 3
        System.out.println("Qoldiq: " + (a3 % b3));       // 2

        System.out.println("_________AMALIY MASALA 2: Foiz hisoblash --- Misol: 1 000 000 so‘mning 12% foizini topish___________");
        double summa = 1000000;     // asosiy summa
        double foiz = 12;           // foiz
        double natija = (summa * foiz) / 100; // formulasi
        System.out.println("12% = " + natija + " so'm");

        System.out.println("_________AMALIY MASALA 3: Kredit to‘lovi (yengil)___________");
        double summa1 = 5000000;  // kredit miqdori
        double foiz1 = 20;        // yillik foiz
        double oy = 12;          // oylar soni
        double foiz_summasi = (summa1 * foiz1) / 100;
        double jami = summa1 + foiz_summasi;
        double oylik = jami / oy;
        System.out.println("Foiz summasi: " + foiz_summasi);
        System.out.println("Jami to'lov: " + jami);
        System.out.println("Oylik to'lov: " + oylik);

        /*🎉 BUGUNGI 3-KUN YAKUNI:
✔ Arifmetik operatorlar
✔ Mantiqiy operatorlar
✔ % qoldiq nima
✔ double natijalar
✔ boolean taqqoslash
✔ Kalkulyator yasadik
✔ Foiz va kredit masalasi ishladik*/

        System.out.println("____________________");
    }
}
