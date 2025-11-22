import java.util.Scanner;

public class dars5Clas2 {

    // 1. FOR sikli — 1 dan 100 gacha yig'indi
    public void yigindiFor() {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("FOR: 1 dan 100 gacha yig'indi = " + sum);
    }

    // 2. FOR sikli — juft sonlar
    public void juftFor() {
        System.out.print("FOR: Juft sonlar = ");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) System.out.print(i + " ");
        }
        System.out.println();
    }

    // 3. FOR sikli — ko'paytma jadvali
    public void kopaytmaFor(int n) {
        System.out.println("FOR: " + n + " ko'paytma jadvali");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }


    // WHILE sikllari -------------------------------------------
    public void yigindiWhile() {
        int i = 1, sum = 0;
        while (i <= 100) {
            sum += i;
            i++;
        }
        System.out.println("WHILE: 1 dan 100 gacha yig'indi = " + sum);
    }

    public void juftWhile() {
        int i = 1;
        System.out.print("WHILE: Juft sonlar = ");
        while (i <= 100) {
            if (i % 2 == 0) System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    public void kopaytmaWhile(int n) {
        int i = 1;
        System.out.println("WHILE: " + n + " ko'paytma jadvali");
        while (i <= 10) {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        }
    }


    // DO-WHILE sikllari ----------------------------------------
    public void yigindiDoWhile() {
        int i = 1, sum = 0;
        do {
            sum += i;
            i++;
        } while (i <= 100);
        System.out.println("DO-WHILE: 1 dan 100 gacha yig'indi = " + sum);
    }

    public void juftDoWhile() {
        int i = 1;
        System.out.print("DO-WHILE: Juft sonlar = ");
        do {
            if (i % 2 == 0) System.out.print(i + " ");
            i++;
        } while (i <= 100);
        System.out.println();
    }

    public void kopaytmaDoWhile(int n) {
        int i = 1;
        System.out.println("DO-WHILE: " + n + " ko'paytma jadvali");
        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);
    }


    // =================== MENYU ===================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        dars5Clas2 obj = new dars5Clas2();

        while (true) {
            System.out.println("\n===== 5-DARS — SIKLLAR MENYUSI =====");
            System.out.println("1. FOR sikllari");
            System.out.println("2. WHILE sikllari");
            System.out.println("3. DO-WHILE sikllari");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");
            int tanlov = sc.nextInt();

            if (tanlov == 0) {
                System.out.println("Dastur tugadi.");
                break;
            }

            switch (tanlov) {
                case 1:
                    System.out.println("\n--- FOR ---");
                    obj.yigindiFor();
                    obj.juftFor();
                    obj.kopaytmaFor(5);
                    break;

                case 2:
                    System.out.println("\n--- WHILE ---");
                    obj.yigindiWhile();
                    obj.juftWhile();
                    obj.kopaytmaWhile(5);
                    break;

                case 3:
                    System.out.println("\n--- DO-WHILE ---");
                    obj.yigindiDoWhile();
                    obj.juftDoWhile();
                    obj.kopaytmaDoWhile(5);
                    break;

                default:
                    System.out.println("Xato tanlov!");
            }
        }
    }
}