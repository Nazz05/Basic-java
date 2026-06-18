# 🎯 Hướng dẫn thiết lập VS Code

## 1️⃣ Chuẩn bị

### Cài Java Development Kit (JDK)
```bash
# Windows (PowerShell as Admin)
choco install openjdk11

# macOS
brew install openjdk@11

# Linux (Ubuntu/Debian)
sudo apt install openjdk-11-jdk
```

### Kiểm tra Java đã cài
```bash
java -version
javac -version
```

---

## 2️⃣ Cài Extension trong VS Code

1. Mở **VS Code**
2. Bấm **Ctrl+Shift+X** (hoặc click Extensions sidebar)
3. Tìm **"Extension Pack for Java"** từ **Microsoft**
4. Click **Install**

![Extension Pack for Java](https://res.cloudinary.com/practicaldev/image/fetch/s--Z5bHLe5N--/c_limit%2Cf_auto%2Cfl_progressive%2Cq_auto%2Cw_880/https://dev-to-uploads.s3.amazonaws.com/uploads/articles/xz1p7ykp3jfvq9r1wxqg.png)

**Hoặc cài từng extension:**
- Language Support for Java (Red Hat)
- Debugger for Java
- Test Runner for Java
- Maven for Java
- Visual Studio IntelliCode

---

## 3️⃣ Mở Project

1. Mở **VS Code**
2. **File → Open Folder** (hoặc **Ctrl+K Ctrl+O**)
3. Chọn: `d:\Visual studio code\Basic-java`
4. Bấm **Select Folder**

---

## 4️⃣ Chạy Chương trình

### Cách 1: Chuột phải → Run Code
1. Mở file `HelloWorld.java`
2. Click chuột phải → **Run Code**
3. Output hiển thị trong terminal

### Cách 2: Nút Play (Code Runner)
1. Mở file Java
2. Click nút **▶ Run** ở góc trên cùng
3. Xem kết quả

### Cách 3: Keyboard Shortcut
1. Mở file Java
2. Bấm **Ctrl+Alt+N**
3. Kết quả hiển thị

### Cách 4: Terminal
```bash
cd d:\Visual studio code\Basic-java
javac src/01_fundamentals/HelloWorld.java
java -cp src 01_fundamentals.HelloWorld
```

---

## 5️⃣ Debug Chương trình

### Đặt Breakpoint
1. Click vào hàng số bên trái của code
2. Sẽ hiện điểm đỏ

### Bắt đầu Debug
1. Bấm **F5** hoặc **Run → Start Debugging**
2. Chọn **Java**
3. Bấm vào **Run** class

### Điều khiển Debug
- **F6** - Bước qua (Step Over)
- **F11** - Bước vào (Step Into)
- **Shift+F11** - Bước ra (Step Out)
- **F5** - Tiếp tục (Continue)

---

## 6️⃣ Cấu hình Maven (tuỳ chọn)

### Cài Maven
```bash
# Windows
choco install maven

# macOS
brew install maven

# Linux
sudo apt install maven
```

### Chạy với Maven
```bash
# Build
mvn clean compile

# Run HelloWorld
mvn exec:java -Dexec.mainClass="01_fundamentals.HelloWorld"

# Run bất kỳ class nào
mvn exec:java -Dexec.mainClass="01_fundamentals.Variables"
```

---

## 7️⃣ Cấu hình Java Version (nếu cần)

### Tạo file `.java-version` (tuỳ chọn)
```
11.0.0
```

### Hoặc trong settings.json của VS Code
```json
{
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-11",
            "path": "/usr/lib/jvm/java-11-openjdk",
            "default": true
        }
    ]
}
```

---

## 8️⃣ Các lệnh hữu ích

```bash
# Xem danh sách các class
dir /s src\*.java

# Compile một file
javac src/01_fundamentals/HelloWorld.java

# Compile tất cả
javac src/01_fundamentals/*.java

# Chạy class
java -cp src 01_fundamentals.HelloWorld

# Xem Java version
java -version

# Xem classpath
echo %CLASSPATH%
```

---

## 🆘 Troubleshooting

### Problem: "java: command not found"
**Giải pháp**: Java chưa được cài hoặc PATH chưa được cấu hình
```bash
java -version  # Kiểm tra
```

### Problem: "class not found"
**Giải pháp**: Tên class không khớp với filename
- File phải: `HelloWorld.java`
- Class phải: `public class HelloWorld {}`

### Problem: "cannot find symbol"
**Giải pháp**: Chữ cái hoa/thường sai
- Kiểm tra: `System.out.println()` không phải `system.out.println()`

### Problem: VS Code không nhận Java Extension
**Giải pháp**:
1. Reload window: **Ctrl+Shift+P** → **"reload window"**
2. Hoặc đóng VS Code, mở lại

### Problem: Maven không tìm thấy
**Giải pháp**: Thêm Maven vào PATH
```bash
# Windows
setx PATH "%PATH%;C:\apache-maven-3.x.x\bin"
```

---

## ✅ Kiểm tra Setup

Chạy lệnh này để kiểm tra:
```bash
# 1. Java
java -version

# 2. Javac
javac -version

# 3. Maven (tuỳ chọn)
mvn -version

# 4. Chạy HelloWorld
cd d:\Visual studio code\Basic-java
javac src/01_fundamentals/HelloWorld.java
java -cp src 01_fundamentals.HelloWorld
```

Nếu thấy **"Hello, World! 👋"** thì setup thành công! 🎉

---

## 🚀 Bước tiếp theo

1. Mở [QUICK_START.md](QUICK_START.md)
2. Chạy tất cả file Phase 1
3. Đọc [01_fundamentals/LESSON.md](src/01_fundamentals/LESSON.md)
4. Làm [01_fundamentals/EXERCISES.md](src/01_fundamentals/EXERCISES.md)

---

**Sẵn sàng? Bắt đầu nào! 💪**
