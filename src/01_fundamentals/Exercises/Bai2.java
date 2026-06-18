public class Bai2 {
    public static void bai2_1(String[] args){
        int number= 17;
        String result = (number % 2 == 0) ? "Chan" : "Le";
        System.out.println("So " + number + " La: " + result);
    }
    public static void bai2_2(String[] args){
        int a = 5, b = 10, c = 7;
        boolean result;
        result = a > b;
        System.out.println("a > b: " + result);
        result = b > c;
        System.out.println("b > c: " + result);
        result = a == c;
        System.out.println("a == c: " + result);
        result = a < b && b < c;
        System.out.println("a < b && b < c: " + result);
        result = a > b || b > c;
        System.out.println("a > b || b > c: " + result);
    }
    public static void main(String[] args){
        bai2_1(args);
        System.out.println("\n");
        bai2_2(args);
    }
}
