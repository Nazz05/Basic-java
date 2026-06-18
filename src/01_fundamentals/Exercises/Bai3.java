public class Bai3 {
    public static void bai3_1(String[] args){
        int score = 75;
        if(score >= 80){
            System.out.println("Xếp loại: Giỏi");
        } else if(score >= 60){
            System.out.println("Xếp loại: Trung bình");
        } else if(score >= 50){
            System.out.println("Xếp loại: Trung bình");
        } else {
            System.out.println("Xếp loại: Yếu");
        }
    }
    public static void bai3_2(String[] args){
        System.out.print("Nhập số tuổi: ");
        int age = Integer.parseInt(System.console().readLine());
        if(age < 13){
            System.out.println("Bạn là em bé");
        }else if(age < 20){
            System.out.println("Bạn là tuổi teen");
        }else if(age < 60){
            System.out.println("Bạn là người lớn");
        }else{
            System.out.println("Bạn là người già");
        }
    }

    public static void bai3_3(String[] args){
        int gia = 100;
        int age = 10;
        if( age < 5){
            System.out.println("Free");
        }else if(age < 12){
            System.out.println("Giá vé: " + (gia * 0.7));
        }else if(age < 65){
            System.out.println("Giá vé: " + gia);
        }else{
            System.out.println("Giá vé: " + (gia * 0.8));
        }
    }
    public static void main(String[] args){
        bai3_1(args);
        bai3_2(args);
        bai3_3(args);
    }
}
