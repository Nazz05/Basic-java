public class Bai5 {
    public static void bai5_1_greet_user(String[] args){
        System.out.println("Xin chao");
    }
    public static void bai5_1_printNumber(int number){
        System.out.println("So vua nhap la: " + number);
    }
    public static void bai5_1_calculateSum(int number){
        int a = number + 1, b = number - 1;
        System.out.println("Tong: " + ( a + b));
    }
    public static void bai5_1_checkEvenOdd(int number){
        if(number % 2 == 0){
            System.out.println("So vua nhap la so chan");
        }else{
            System.out.println("So vua nhap la so le");
        }
    }
    public static void bai5_2_calculateArea(double radius){
        double area = Math.PI * radius * radius;
        System.out.println("Dien tich hinh tron: " + area);
    }
    public static void main(String[] args){
        bai5_1_greet_user(args);
        int n = 0;
        System.out.print("Nhap so: ");
        n = Integer.parseInt(System.console().readline());
        bai5_1_printNumber(n);
        bai5_1_calculateSum(n);
        bai5_1_checkEvenOdd(n);
        bai5_2_calculateArea(5.0);
    }
}
