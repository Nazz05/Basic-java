public class Bai4 {
    public static void main(String[] args){
        //Bai4.1
        int dem = 1;
        for(int i = 1; i <= 10; i++){
            System.out.println("Số thứ " + dem + ": " + i);
            dem++;
        }
        dem = 1;
        while(dem <= 10){
            System.out.println("Số thứ " + dem + ": " + dem);
            dem++;
        }
        dem = 1;
        do{
            System.out.println("Số thứ " + dem + ": " + dem);
            dem++;
        }while(dem <= 10);
        //Bai4.2
        int so = 7;
        for(int i = 1; i <= 10; i++){
            System.out.println(so + " x " + i + " = " + (so * i));
        }
        //Bai4.3
        int sum = 0;
        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        System.out.println("Tổng từ 1 đến 100: " + sum);
        sum = 0;
        for(int i = 0; i <= 50; i+=2){
            sum += i;
        }
        System.out.println("Tổng các số chẵn từ 0 đến 50: " + sum);
        sum = 0;
        for(int i = 1; i <= 50; i+=2){
            sum += i;
        }
        System.out.println("Tổng các số lẻ từ 1 đến 50: " + sum);
        //Bai4.4
        System.out.println("Các số nguyên dương nhỏ hơn 30 là: ");
        for(int i = 1; i <= 30; i++){
            int snt = 0;
            for(int j = 1; j <= i; j++){
                if(i % j == 0){
                    snt++;
                }
            }
            if(snt == 2){
                System.out.println(i);
            }
        }
        //Bai4.5
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 5; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
