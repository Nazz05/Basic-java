// Học về phương thức (Methods) trong Java

public class Methods {
    
    // 1. Phương thức không có tham số, không trả về giá trị
    public static void sayHello() {
        System.out.println("Xin chào!");
    }
    
    // 2. Phương thức với tham số, không trả về giá trị
    public static void greet(String name) {
        System.out.println("Xin chào, " + name + "!");
    }
    
    // 3. Phương thức có tham số, trả về giá trị
    public static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
    
    // 4. Phương thức với nhiều tham số
    public static double calculateAverage(double score1, double score2, double score3) {
        double average = (score1 + score2 + score3) / 3;
        return average;
    }
    
    // 5. Phương thức kiểm tra số nguyên tố
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    // 6. Phương thức tính giai thừa (recursion)
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    // Main method - nơi chương trình bắt đầu chạy
    public static void main(String[] args) {
        System.out.println("=== GỌI CÁC PHƯƠNG THỨC ===\n");
        
        // Gọi phương thức 1
        sayHello();
        
        // Gọi phương thức 2
        greet("Bạn");
        greet("Java");
        
        // Gọi phương thức 3
        int result = add(5, 3);
        System.out.println("5 + 3 = " + result);
        
        // Gọi phương thức 4
        double avg = calculateAverage(85, 90, 88);
        System.out.println("Điểm trung bình: " + avg);
        
        // Gọi phương thức 5
        System.out.println("\n=== KIỂM TRA SỐ NGUYÊN TỐ ===");
        System.out.println("7 là số nguyên tố: " + isPrime(7));
        System.out.println("10 là số nguyên tố: " + isPrime(10));
        System.out.println("13 là số nguyên tố: " + isPrime(13));
        
        // Gọi phương thức 6
        System.out.println("\n=== TÍNH GIAI THỪA ===");
        System.out.println("5! = " + factorial(5));
        System.out.println("3! = " + factorial(3));
    }
}
