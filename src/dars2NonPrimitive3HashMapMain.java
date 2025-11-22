import java.util.HashMap;

public class dars2NonPrimitive3HashMapMain {
    public static void main(String[] args) {
        System.out.println("____________________");

        HashMap<String, Integer> yoshlar = new HashMap<>();

        yoshlar.put("Ali", 20);
        yoshlar.put("Vali", 25);

        System.out.println(yoshlar.get("Ali")); // 20
        System.out.println(yoshlar); // {Ali=20, Vali=25}

        System.out.println("____________________");
    }
}
