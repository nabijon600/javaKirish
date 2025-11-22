import java.util.Scanner;
// Scanner — foydalanuvchidan kiritilgan ma'lumotlarni olish uchun kerak

public class dars5ForWhileDowhileMain {
    public static void main(String[] args) {

        // Ekranga dastur sarlavhasini chiqarish
        System.out.println("____________________");
        System.out.println("_________Java – 5-dars: Sikllar bo‘yicha amaliy menyu dasturi__________");

        Scanner sc = new Scanner(System.in);
        // Scanner obyekti — foydalanuvchi tanlov kiritishi uchun

        dars5Clas2 obj = new dars5Clas2();
        // dars5Clas2 — ichida FOR, WHILE, DO-WHILE funksiyalari bor class
        // obj — shu classning obyekti (funksiyalarni chaqirish uchun kerak)

        while (true) {
            // cheksiz sikl — menyu doim qayta chiqishi uchun
            // 0 ni tanlaganda break bilan to'xtaydi

            System.out.println("1. FOR sikllari");
            System.out.println("2. WHILE sikllari");
            System.out.println("3. DO-WHILE sikllari");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");

            int tanlov = sc.nextInt();
            // foydalanuvchi tanlov qiladi (1, 2, 3 yoki 0)

            if (tanlov == 0) {
                // agar foydalanuvchi 0 ni tanlasa → dastur tugaydi
                System.out.println("Dastur tugadi.");
                break;
            }

            // foydalanuvchi tanloviga qarab funksiyalarni bajarish
            switch (tanlov) {

                case 1:
                    // Agar 1 tanlansa → FOR sikllari
                    System.out.println("\n--- FOR ---");

                    obj.yigindiFor();   // FOR yordamida 1 dan 100 gacha yig‘indi
                    obj.juftFor();      // FOR bilan juft sonlarni chiqarish
                    obj.kopaytmaFor(5); // FOR bilan 5 lik ko‘paytma jadvali
                    break;


                case 2:
                    // Agar 2 tanlansa → WHILE sikllari
                    System.out.println("\n--- WHILE ---");

                    obj.yigindiWhile();    // WHILE bilan yig‘indi
                    obj.juftWhile();       // WHILE bilan juft sonlar
                    obj.kopaytmaWhile(5);  // WHILE bilan 5 lik jadval
                    break;


                case 3:
                    // Agar 3 tanlansa → DO-WHILE sikllari
                    System.out.println("\n--- DO-WHILE ---");

                    obj.yigindiDoWhile();    // DO-WHILE bilan yig‘indi
                    obj.juftDoWhile();       // DO-WHILE bilan juft sonlar
                    obj.kopaytmaDoWhile(5);  // DO-WHILE bilan 5 lik jadval
                    break;


                default:
                    // noto'g'ri tanlov kiritilsa
                    System.out.println("Xato tanlov!");
            }
        }

        /*
        FOR → takror soni oldindan aniq bo‘lsa ishlatiladi.
        WHILE → takror soni noma’lum bo‘lsa, shart to‘g‘ri bo‘lsa ishlaydi.
        DO-WHILE → shart oxirida tekshiriladi, kamida bir marta bajariladi.
        */

        System.out.println("____________________");
    }
}
