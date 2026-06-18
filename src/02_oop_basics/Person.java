// LESSON - Phase 2: OOP Cơ bản

// 1. Định nghĩa một Class
public class Person {
    // Attributes (Thuộc tính/Field)
    public String name;
    public int age;
    public String email;
    
    // Constructor - Phương thức khởi tạo object
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
    
    // Constructor không tham số (no-arg constructor)
    public Person() {
        this.name = "Unknown";
        this.age = 0;
        this.email = "";
    }
    
    // Methods
    public void introduce() {
        System.out.println("Tôi tên là " + name + ", " + age + " tuổi");
    }
    
    public void sendEmail(String message) {
        System.out.println("Gửi email tới " + email + ": " + message);
    }
    
    public void haveBirthday() {
        age++;
        System.out.println(name + " vừa tròn " + age + " tuổi!");
    }
    
    // Main - để chạy demo
    public static void main(String[] args) {
        // Tạo object từ class Person
        Person person1 = new Person("Bạn", 25, "friend@email.com");
        Person person2 = new Person("Java", 30, "java@learning.com");
        Person person3 = new Person();  // Dùng constructor không tham số
        
        // Sử dụng object
        person1.introduce();
        person2.introduce();
        
        // Gọi method
        person1.sendEmail("Xin chào!");
        
        // Thay đổi thuộc tính
        person1.age = 26;
        person1.haveBirthday();
        
        // Kiểm tra các field
        System.out.println("Email của person2: " + person2.email);
    }
}
