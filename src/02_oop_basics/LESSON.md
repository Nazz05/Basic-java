# 📖 LESSON - Phase 2: OOP Cơ bản

## Mục tiêu
Hiểu Object-Oriented Programming - lập trình hướng đối tượng.

---

## 1️⃣ Class và Object
**File**: `Person.java`

**Class** là một bản thiết kế (blueprint)
**Object** là một thể hiện cụ thể của class

### Cấu trúc Class:
```java
public class ClassName {
    // 1. Attributes (Thuộc tính)
    public String name;
    
    // 2. Constructor (Hàm khởi tạo)
    public ClassName(String name) {
        this.name = name;
    }
    
    // 3. Methods (Phương thức)
    public void sayName() {
        System.out.println("I'm " + name);
    }
}
```

### Tạo Object:
```java
ClassName obj = new ClassName("John");
obj.sayName();
```

---

## 2️⃣ Constructor
**Constructor** là phương thức đặc biệt chạy khi tạo object.

### Quy tắc:
- Cùng tên với class
- Không có return type
- Có thể có nhiều constructor (overloading)

### Ví dụ:
```java
public class Student {
    public String name;
    public int age;
    
    // Constructor 1
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Constructor 2 (no-arg)
    public Student() {
        this.name = "Unknown";
        this.age = 0;
    }
}
```

---

## 3️⃣ Encapsulation (Đóng gói)
**File**: `BankAccount.java`

Encapsulation là kỹ thuật che giấu các chi tiết bên trong của object.

### Lợi ích:
- Bảo vệ dữ liệu
- Kiểm soát truy cập
- Dễ bảo trì

### Access Modifiers:
```java
public       // Ai cũng truy cập được
private      // Chỉ có class này truy cập
protected    // Class con truy cập được
(default)    // Cùng package truy cập được
```

### Getter & Setter:
```java
private double balance;

public double getBalance() {
    return balance;
}

public void setBalance(double amount) {
    if (amount >= 0) {
        this.balance = amount;
    }
}
```

---

## 4️⃣ Cách hoạt động Object
```
1. Khai báo: String obj;          // obj = null
2. Khởi tạo: obj = new String(); // Tạo object trong memory
3. Sử dụng:  obj.method();       // Gọi phương thức
```

---

## 🎯 Tóm tắt
✅ Class là bản thiết kế
✅ Object là thể hiện
✅ Constructor khởi tạo object
✅ Encapsulation bảo vệ dữ liệu

---

## Phía trước: Inheritance
Kế thừa cho phép reuse code từ class khác.

```
Animal (parent)
  ↑
Dog extends Animal
Cat extends Animal
```
