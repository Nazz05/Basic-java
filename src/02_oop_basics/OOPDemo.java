// Ví dụ tổng hợp cho Phase 2: OOP cơ bản

public class OOPDemo {
    public static void main(String[] args) {
        Person person = new Person("An", 20, "an@example.com");
        person.introduce();
        person.haveBirthday();
        person.sendEmail("Chào mừng bạn đến với Java!");

        BankAccount account = new BankAccount("AC001", "An", 500000);
        account.displayInfo();
        account.deposit(250000);
        account.withdraw(100000);
        System.out.println("Số dư cuối: " + account.getBalance());
    }
}
