# 📖 LESSON - Phase 5: Exception Handling & File I/O

## Mục tiêu
Xử lý lỗi và làm việc với file.

---

## Try-Catch-Finally

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Lỗi: " + e.getMessage());
} finally {
    System.out.println("Luôn thực hiện");
}
```

---

## File I/O

```java
import java.io.*;

// Đọc file
BufferedReader reader = new BufferedReader(
    new FileReader("file.txt")
);
String line = reader.readLine();
reader.close();

// Ghi file
BufferedWriter writer = new BufferedWriter(
    new FileWriter("output.txt")
);
writer.write("Hello!");
writer.close();
```
