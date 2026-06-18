// Học về mảng (Arrays) trong Java

public class Arrays {
    public static void main(String[] args) {
        // 1. Khai báo và khởi tạo mảng
        System.out.println("=== MẢNG CƠ BẢN ===");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Phần tử đầu tiên: " + numbers[0]);
        System.out.println("Phần tử cuối: " + numbers[4]);
        System.out.println("Độ dài mảng: " + numbers.length);
        
        // 2. Duyệt mảng với for
        System.out.println("\n=== DUYỆT MẢNG ===");
        System.out.println("Các phần tử:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
        
        // 3. For-each loop
        System.out.println("\n=== FOR-EACH LOOP ===");
        System.out.println("Các phần tử (for-each):");
        for (int num : numbers) {
            System.out.println(num);
        }
        
        // 4. Mảng String
        System.out.println("\n=== MẢNG STRING ===");
        String[] fruits = {"Táo", "Chuối", "Cam", "Dâu"};
        for (String fruit : fruits) {
            System.out.println("Trái: " + fruit);
        }
        
        // 5. Tìm max
        System.out.println("\n=== TÌM MAX ===");
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Số lớn nhất: " + max);
        
        // 6. Mảng 2 chiều (Matrix)
        System.out.println("\n=== MẢNG 2 CHIỀU ===");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
