public class dars5Clas {

    // 1. 1 dan 100 gacha yig'indi (for)
    public void yigindiFor() {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("For sikli: 1 dan 100 gacha yig'indi = " + sum);
    }

    // 2. 1 dan 100 gacha juft sonlar (while)
    public void juftWhile() {
        int i = 1;
        System.out.print("While sikli: Juft sonlar = ");
        while (i <= 100) {
            if (i % 2 == 0) System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    // 3. Ko'paytma jadvali (do-while)
    public void kopaytmaDoWhile(int n) {
        int i = 1;
        System.out.println("Do-while sikli: " + n + " ko'paytma jadvali");
        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);
    }

    public static void main(String[] args) {
        dars5Clas misol = new dars5Clas();

        misol.yigindiFor();
        misol.juftWhile();
        misol.kopaytmaDoWhile(5);
    }
}
