// Encapsulation - Đóng gói - Che giấu dữ liệu bên trong

public class BankAccount {
    // Private - Chỉ có thể truy cập trong class này
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    // Getter - Đọc giá trị
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    // Setter - Ghi giá trị
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Tên chủ tài khoản không hợp lệ!");
        }
    }
    
    // Business logic methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Gửi tiền: " + amount + ", Số dư: " + balance);
        } else {
            System.out.println("Số tiền gửi phải lớn hơn 0!");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Rút tiền: " + amount + ", Số dư: " + balance);
        } else {
            System.out.println("Số tiền rút không hợp lệ!");
        }
    }
    
    public void displayInfo() {
        System.out.println("=== Thông tin tài khoản ===");
        System.out.println("Chủ tài khoản: " + accountHolder);
        System.out.println("Số tài khoản: " + accountNumber);
        System.out.println("Số dư: " + balance);
    }
    
    public static void main(String[] args) {
        // Tạo tài khoản
        BankAccount account = new BankAccount("123456789", "Nguyễn Văn A", 1000000);
        
        // Hiển thị thông tin
        account.displayInfo();
        
        // Gửi tiền
        System.out.println("\n--- Gửi tiền ---");
        account.deposit(500000);
        
        // Rút tiền
        System.out.println("\n--- Rút tiền ---");
        account.withdraw(200000);
        
        // Cố gắng rút quá số dư
        System.out.println("\n--- Cố gắng rút quá số dư ---");
        account.withdraw(2000000);
        
        // Lấy thông tin
        System.out.println("\nSố dư hiện tại: " + account.getBalance());
        
        // Cố gắng truy cập trực tiếp (sẽ lỗi)
        // System.out.println(account.balance);  // ERROR! balance là private
    }
}
