public class dars4ShartOperatorlariMain {
    public static void main(String[] args) {
        System.out.println("____________________");
        System.out.println("_________NESTED IF — ichma-ich shartlar__________");
        int yosh = 19;
        boolean passport = true;
        if (yosh >= 18) {
            if (passport) {
                System.out.println("Kirish mumkin");
            } else {
                System.out.println("Passport kerak");
            }
        } else {
            System.out.println("Yosh yetmaydi");
        }

        System.out.println("_________SWITCH MISOL: HAFTA KUNLARI___________");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Dushanba");
                break;                               // break bo'lmasa kod davom etib ketadi

            case 2:
                System.out.println("Seshanba");
                break;

            case 3:
                System.out.println("Chorshanba");
                break;

            default:
                System.out.println("Noma'lum kun");
        }

        String fruit = "apple";
        switch (fruit) {
            case "apple":
                System.out.println("Olma");
                break;

            case "banana":
                System.out.println("Banan");
                break;

            default:
                System.out.println("Noma'lum meva");
        }

        System.out.println("_________Mini Vazifa 1: Odd / Even (Juft / Toq)___________");
        int son = 9;
        if (son % 2 == 0) {                 // qoldiq 0 bo'lsa juft
            System.out.println("Juft");
        } else {
            System.out.println("Toq");
        }

        int son1 = 9;
        switch (son1 % 2) {                  // faqat qoldiqni tekshiramiz
            case 0:
                System.out.println("Juft");
                break;

            case 1:
                System.out.println("Toq");
                break;

            default:
                System.out.println("Xato");
        }



        System.out.println("_________Misol 2: Mantiqiy operatorlar (&&, ||, !)___________");


/*Bu safar Siz so‘ragan barcha mavzular to‘liq bo‘ladi:
✔ if / else — TUSHUNTIRILGAN
✔ switch — TO‘LIQ QILAMIZ
✔ odd/even — mini vazifa
✔ grading system — mini vazifa
✔ esda qolish kerak bo‘lgan qoidalar
Hammasini boshidan silliq, tartibli qilib yozib beraman.
🎯 4-KUN MAVZU: Shart operatorlari
📌 Bugun biz quyidagilarni o‘rganamiz:
1️⃣ if / else
2️⃣ else if
3️⃣ nested if
4️⃣ switch-case
5️⃣ Mini vazifa 1: odd/even (juft/toq)
6️⃣ Mini vazifa 2: grading system (baho chiqarish)
7️⃣ Muhim esda qoladigan qoidalar*/

        System.out.println("____________________");
    }
}
