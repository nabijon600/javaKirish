import java.util.Scanner;

public class Dars6ArraysMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Dars6Arrays obj = new Dars6Arrays();

        // Misol uchun massiv:
        int[] arr = {5, 12, 9, 41, 30};

        while (true) {
            System.out.println("\n===== 6-KUN: MASSIVLAR MENYUSI =====");
            System.out.println("1. Massivni chiqarish");
            System.out.println("2. Eng katta son");
            System.out.println("3. Eng kichik son");
            System.out.println("4. Yig'indi");
            System.out.println("5. Juft sonlar");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");

            int t = sc.nextInt();

            if (t == 0) {
                System.out.println("Dastur tugadi.");
                break;
            }

            switch (t) {
                case 1: obj.printArray(arr); break;
                case 2: obj.findMax(arr); break;
                case 3: obj.findMin(arr); break;
                case 4: obj.sumArray(arr); break;
                case 5: obj.printEven(arr); break;
                default: System.out.println("Xato tanlov!");
            }
        }
    }
}
