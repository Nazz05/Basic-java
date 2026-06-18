// Ví dụ tổng hợp cho Phase 7: Mini Projects

import java.util.ArrayList;

public class ProjectDemo {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        tasks.add("Học Variables");
        tasks.add("Học If/Else");
        tasks.add("Học OOP");

        System.out.println("To-do list:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }

        System.out.println("\nGợi ý project đầu tiên: Calculator, Student Manager, hoặc To-do List.");
    }
}
