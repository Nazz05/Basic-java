import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

// Ví dụ tổng hợp cho Phase 5: Exception và File I/O
public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Đã bắt lỗi chia cho 0: " + e.getMessage());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("demo-output.txt"))) {
            writer.write("Xin chào từ Java!");
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }
}
