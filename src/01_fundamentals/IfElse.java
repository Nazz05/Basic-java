// Học về điều kiện if/else trong Java

public class IfElse {
    public static void main(String[] args) {
        // 1. Lệnh if đơn giản
        System.out.println("=== IF ĐƠN GIẢN ===");
        int age = 18;
        if (age >= 18) {
            System.out.println("Bạn đủ tuổi để lái xe");
        }
        
        // 2. If...else
        System.out.println("\n=== IF...ELSE ===");
        int score = 50;
        if (score >= 50) {
            System.out.println("Bạn đã đạt");
        } else {
            System.out.println("Bạn chưa đạt");
        }
        
        // 3. If...else if...else
        System.out.println("\n=== IF...ELSE IF...ELSE ===");
        score = 75;
        if (score >= 80) {
            System.out.println("Xếp loại: Giỏi");
        } else if (score >= 60) {
            System.out.println("Xếp loại: Khá");
        } else if (score >= 50) {
            System.out.println("Xếp loại: Trung bình");
        } else {
            System.out.println("Xếp loại: Yếu");
        }
        
        // 4. Nested if (if lồng nhau)
        System.out.println("\n=== NESTED IF ===");
        int year = 2024;
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    System.out.println(year + " là năm nhuận");
                } else {
                    System.out.println(year + " không là năm nhuận");
                }
            } else {
                System.out.println(year + " là năm nhuận");
            }
        } else {
            System.out.println(year + " không là năm nhuận");
        }
        
        // 5. Ternary operator (toán tử ba ngôi)
        System.out.println("\n=== TERNARY OPERATOR ===");
        int number = 15;
        String result = (number % 2 == 0) ? "Chẵn" : "Lẻ";
        System.out.println(number + " là số " + result);
    }
}
