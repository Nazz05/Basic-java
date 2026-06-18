// Học về biến (Variables) và các kiểu dữ liệu trong Java

public class Variables {
    public static void main(String[] args) {
        // 1. Integer (số nguyên)
        int age = 25;
        int score = 100;
        System.out.println("Tuổi: " + age);
        System.out.println("Điểm: " + score);
        
        // 2. Double (số thập phân)
        double height = 5.9;
        double price = 19.99;
        System.out.println("Chiều cao: " + height);
        System.out.println("Giá: $" + price);
        
        // 3. String (chuỗi ký tự)
        String name = "Bạn";
        String city = "Hà Nội";
        System.out.println("Tên: " + name);
        System.out.println("Thành phố: " + city);
        
        // 4. Boolean (đúng/sai)
        boolean isStudent = true;
        boolean isWorking = false;
        System.out.println("Là sinh viên: " + isStudent);
        System.out.println("Đang làm việc: " + isWorking);
        
        // 5. Character (ký tự đơn)
        char grade = 'A';
        System.out.println("Xếp loại: " + grade);
        
        // 6. Long (số nguyên lớn)
        long population = 1000000000L;
        System.out.println("Dân số: " + population);
        
        // 7. Float (số thập phân nhỏ)
        float temperature = 36.5f;
        System.out.println("Nhiệt độ: " + temperature);
        
        // Thay đổi giá trị
        age = 26;
        System.out.println("Tuổi mới: " + age);
    }
}
