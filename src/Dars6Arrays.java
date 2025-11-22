public class Dars6Arrays {

    // 1. Massiv elementlarini chiqarish
    public void printArray(int[] arr) {
        System.out.print("Massiv elementlari: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 2. Eng katta son
    public void findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Eng katta: " + max);
    }

    // 3. Eng kichik son
    public void findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
        }
        System.out.println("Eng kichik: " + min);
    }

    // 4. Yig'indi
    public void sumArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) sum += arr[i];
        System.out.println("Yig'indi: " + sum);
    }

    // 5. Juft sonlar
    public void printEven(int[] arr) {
        System.out.print("Juft sonlar: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
