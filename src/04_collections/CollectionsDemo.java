import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

// Ví dụ tổng hợp cho Phase 4: Collections
public class CollectionsDemo {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("An");
        students.add("Bình");
        students.add("Chi");

        System.out.println("Danh sách sinh viên:");
        for (String student : students) {
            System.out.println(student);
        }

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("An", 8);
        scores.put("Bình", 9);
        scores.put("Chi", 7);

        System.out.println("\nĐiểm của An: " + scores.get("An"));

        HashSet<String> tags = new HashSet<>();
        tags.add("java");
        tags.add("oop");
        tags.add("java");

        System.out.println("\nSố tag không trùng: " + tags.size());
    }
}
