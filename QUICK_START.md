# ⚡ Quick Start Guide

## 🚀 Bắt đầu ngay

### 1. Chạy chương trình Hello World
Mở terminal và chạy:
```bash
cd d:\Visual studio code\Basic-java

# Cách 1: Dùng javac & java
javac src/01_fundamentals/HelloWorld.java
java -cp src 01_fundamentals.HelloWorld

# Cách 2: Dùng Maven (nếu đã cài Maven)
mvn clean compile
mvn exec:java -Dexec.mainClass="01_fundamentals.HelloWorld"
```

### 2. Chạy các chương trình khác
```bash
# Variables.java
javac src/01_fundamentals/Variables.java
java -cp src 01_fundamentals.Variables

# Operators.java
javac src/01_fundamentals/Operators.java
java -cp src 01_fundamentals.Operators

# ... và cứ như thế
```

---

## 📚 Cấu trúc Project

```
Basic-java/
├── README.md                 # Lộ trình học
├── QUICK_START.md           # File này
├── pom.xml                  # Maven config
└── src/
    ├── 01_fundamentals/     # Phase 1: Cơ bản
    │   ├── HelloWorld.java
    │   ├── Variables.java
    │   ├── Operators.java
    │   ├── IfElse.java
    │   ├── Loops.java
    │   ├── Methods.java
    │   ├── Arrays.java
    │   ├── Switch.java
    │   ├── LESSON.md
    │   └── EXERCISES.md
    ├── 02_oop_basics/       # Phase 2: OOP Cơ bản
    │   ├── Person.java
    │   ├── BankAccount.java
    │   └── LESSON.md
    ├── 03_oop_advanced/     # Phase 3: OOP Nâng cao
    ├── 04_collections/      # Phase 4: Collections
    ├── 05_exception_files/  # Phase 5: Exceptions
    ├── 06_advanced/         # Phase 6: Advanced
    └── 07_projects/         # Phase 7: Projects
```

---

## ✅ Checklist để bắt đầu

- [ ] Tải VS Code
- [ ] Cài Extension "Extension Pack for Java"
- [ ] Mở folder Basic-java trong VS Code
- [ ] Chạy HelloWorld.java (F5)
- [ ] Đọc LESSON.md trong 01_fundamentals
- [ ] Chạy tất cả file .java trong Phase 1
- [ ] Làm bài tập EXERCISES.md
- [ ] Chuyển sang Phase 2

---

## 🔧 Cài đặt cần thiết

### Java Development Kit (JDK)
```bash
# Windows (PowerShell as Admin)
choco install openjdk11

# macOS
brew install openjdk@11

# Linux (Ubuntu/Debian)
sudo apt-get install openjdk-11-jdk
```

### Maven (tuỳ chọn)
```bash
# Windows
choco install maven

# macOS
brew install maven

# Linux
sudo apt-get install maven
```

---

## 💡 Tips

1. **Gõ tay tất cả code** - Đừng copy-paste
2. **Chạy sau mỗi thay đổi** - Xem ngay kết quả
3. **Đọc kỹ error message** - Java báo lỗi rất chi tiết
4. **Thêm comment** - Giải thích code của bạn
5. **Làm bài tập** - Không bỏ qua EXERCISES.md

---

## 🆘 Gặp vấn đề?

### Error: "class not found"
```
Nguyên nhân: Tên file không khớp tên class
Giải pháp: public class ClassName {} phải khớp với ClassName.java
```

### Error: "cannot find symbol"
```
Nguyên nhân: Biến/method không được khai báo
Giải pháp: Kiểm tra chữ cái hoa/thường, import class cần thiết
```

### Error: "method main not found"
```
Nguyên nhân: Chương trình không có main method
Giải pháp: Thêm: public static void main(String[] args) {}
```

---

## 📞 Tài liệu tham khảo

- [Oracle Java Documentation](https://docs.oracle.com/javase/tutorial/)
- [Java API Docs](https://docs.oracle.com/javase/8/docs/api/)
- [GeeksforGeeks Java](https://www.geeksforgeeks.org/java/)
- [W3Schools Java](https://www.w3schools.com/java/)

---

**Sẵn sàng? Bắt đầu từ Phase 1 ngay! 🎯**
