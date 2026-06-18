// Học về vòng lặp (Loops) trong Java

public class Loops {
    public static void main(String[] args) {
        // 1. For loop - vòng lặp khi biết số lần lặp
        System.out.println("=== FOR LOOP ===");
        System.out.println("In từ 1 đến 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        
        // 2. While loop - lặp khi điều kiện đúng
        System.out.println("\n=== WHILE LOOP ===");
        System.out.println("Đếm từ 10 xuống 1:");
        int count = 10;
        while (count >= 1) {
            System.out.println(count);
            count--;
        }
        
        // 3. Do-While loop - chạy ít nhất một lần
        System.out.println("\n=== DO-WHILE LOOP ===");
        System.out.println("Bảng cửu chương 3:");
        int j = 1;
        do {
            System.out.println("3 × " + j + " = " + (3 * j));
            j++;
        } while (j <= 10);
        
        // 4. For loop với các vòng lặp lồng nhau
        System.out.println("\n=== FOR LOOP LỒNG NHAU ===");
        System.out.println("Bảng cửu chương:");
        for (int multiplier = 1; multiplier <= 3; multiplier++) {
            for (int num = 1; num <= 5; num++) {
                System.out.print(multiplier * num + "\t");
            }
            System.out.println();
        }
        
        // 5. Break - thoát khỏi vòng lặp
        System.out.println("\n=== BREAK ===");
        System.out.println("Tìm số 5:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Tìm thấy 5!");
                break;  // Thoát vòng lặp
            }
            System.out.println("Đang tìm... " + i);
        }
        
        // 6. Continue - bỏ qua lần lặp hiện tại
        System.out.println("\n=== CONTINUE ===");
        System.out.println("In các số chẵn từ 1 đến 10:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                continue;  // Bỏ qua số lẻ
            }
            System.out.println(i);
        }
    }
}
