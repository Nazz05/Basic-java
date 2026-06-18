public class Bai1 {
    public static void bai1_1(String[] args){
        System.out.println("Nguyễn Hoài Nam");
        System.out.println("21");
        System.out.println("Hà Nội");
        System.out.println("180.1");
    }
    public static void bai1_2(String[] args){
        int num1 = 10;
        int num2 = 20;
        int num3 = 30;
        System.out.println("Tổng: " + (num1 + num2 + num3));
        System.out.println("Hiệu: " + (num1 - num2 - num3));
        System.out.println("Tích: " + (num1 * num2 * num3));
        System.out.println("Thương: " + (num1 / num2 / num3));
        System.out.println("Trung bình cộng: " + (num1 + num2 + num3) / 3);
    }
    public static void main(String[] args){
        bai1_1(args);
        System.out.println("\n");
        bai1_2(args);
    }
}
