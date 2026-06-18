// Học về các toán tử (Operators) trong Java

public class Operators {
    public static void main(String[] args) {
        // 1. Toán tử số học
        System.out.println("=== TOÁN TỬ SỐ HỌC ===");
        int a = 10;
        int b = 3;
        System.out.println("a + b = " + (a + b));  // Cộng
        System.out.println("a - b = " + (a - b));  // Trừ
        System.out.println("a * b = " + (a * b));  // Nhân
        System.out.println("a / b = " + (a / b));  // Chia
        System.out.println("a % b = " + (a % b));  // Chia lấy dư (Modulo)
        
        // 2. Toán tử so sánh
        System.out.println("\n=== TOÁN TỬ SO SÁNH ===");
        System.out.println("a == b: " + (a == b));  // Bằng?
        System.out.println("a != b: " + (a != b));  // Khác?
        System.out.println("a > b: " + (a > b));    // Lớn hơn?
        System.out.println("a < b: " + (a < b));    // Nhỏ hơn?
        System.out.println("a >= b: " + (a >= b));  // Lớn hơn hoặc bằng?
        System.out.println("a <= b: " + (a <= b));  // Nhỏ hơn hoặc bằng?
        
        // 3. Toán tử logic
        System.out.println("\n=== TOÁN TỬ LOGIC ===");
        boolean x = true;
        boolean y = false;
        System.out.println("x && y (AND): " + (x && y));  // Cả hai đều đúng?
        System.out.println("x || y (OR): " + (x || y));   // Ít nhất một đúng?
        System.out.println("!x (NOT): " + (!x));          // Đảo ngược
        
        // 4. Toán tử gán
        System.out.println("\n=== TOÁN TỬ GÁN ===");
        int c = 5;
        System.out.println("c = " + c);
        c += 3;  // c = c + 3
        System.out.println("c += 3 → c = " + c);
        c -= 2;  // c = c - 2
        System.out.println("c -= 2 → c = " + c);
        c *= 2;  // c = c * 2
        System.out.println("c *= 2 → c = " + c);
        
        // 5. Toán tử tăng/giảm
        System.out.println("\n=== TOÁN TỬ TĂNG/GIẢM ===");
        int d = 5;
        System.out.println("d = " + d);
        System.out.println("d++ (post-increment): " + (d++));  // In ra 5, sau đó d = 6
        System.out.println("Sau d++, d = " + d);
        System.out.println("++d (pre-increment): " + (++d));   // d = 7, sau đó in ra 7
        System.out.println("d-- (post-decrement): " + (d--));  // In ra 7, sau đó d = 6
        System.out.println("--d (pre-decrement): " + (--d));   // d = 5, sau đó in ra 5
    }
}
