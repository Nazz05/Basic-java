// Switch Statement - Lựa chọn từ nhiều trường hợp

public class Switch {
    public static void main(String[] args) {
        // 1. Switch cơ bản
        System.out.println("=== SWITCH STATEMENT ===");
        int day = 3;
        String dayName;
        
        switch (day) {
            case 1:
                dayName = "Thứ Hai";
                break;
            case 2:
                dayName = "Thứ Ba";
                break;
            case 3:
                dayName = "Thứ Tư";
                break;
            case 4:
                dayName = "Thứ Năm";
                break;
            case 5:
                dayName = "Thứ Sáu";
                break;
            case 6:
                dayName = "Thứ Bảy";
                break;
            case 7:
                dayName = "Chủ Nhật";
                break;
            default:
                dayName = "Không hợp lệ";
        }
        System.out.println("Ngày " + day + " là " + dayName);
        
        // 2. Switch với String
        System.out.println("\n=== SWITCH VỚI STRING ===");
        String grade = "A";
        int points;
        
        switch (grade) {
            case "A":
                points = 90;
                break;
            case "B":
                points = 80;
                break;
            case "C":
                points = 70;
                break;
            case "D":
                points = 60;
                break;
            default:
                points = 0;
        }
        System.out.println("Điểm xếp loại " + grade + ": " + points);
        
        // 3. Switch với menu
        System.out.println("\n=== MENU ===");
        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println("Bạn chọn Cộng");
                System.out.println("Kết quả: " + (10 + 5));
                break;
            case 2:
                System.out.println("Bạn chọn Trừ");
                System.out.println("Kết quả: " + (10 - 5));
                break;
            case 3:
                System.out.println("Bạn chọn Nhân");
                System.out.println("Kết quả: " + (10 * 5));
                break;
            case 4:
                System.out.println("Bạn chọn Chia");
                System.out.println("Kết quả: " + (10 / 5));
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }
}
