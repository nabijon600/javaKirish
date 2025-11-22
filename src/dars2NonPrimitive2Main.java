import java.util.ArrayList;

public class dars2NonPrimitive2Main {
    public static void main(String[] args) {
        System.out.println("____________________");

        ArrayList<String> ismlar = new ArrayList<>();

        ismlar.add("Ali");
        ismlar.add("Vali");
        ismlar.add("Soli");

        System.out.println(ismlar);     // [Ali, Vali, Soli]
        System.out.println(ismlar.get(0)); // Ali

        ismlar.remove(1); // Vali yo‘q bo‘ladi

        System.out.println(ismlar); // [Ali, Soli]

        System.out.println("____________________");
    }
}
