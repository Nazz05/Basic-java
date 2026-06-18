# 🎓 Hướng dẫn: 5 bước bắt đầu học Java

## Bước 1️⃣: Chuẩn bị môi trường (15 phút)

Xem [SETUP.md](SETUP.md) và hoàn thành:
- ✅ Cài Java Development Kit (JDK 11+)
- ✅ Cài VS Code
- ✅ Cài Extension Pack for Java
- ✅ Mở folder Basic-java
- ✅ Test bằng `HelloWorld.java`

**Mục đích**: Chắc chắn setup đã đúng

---

## Bước 2️⃣: Hiểu cấu trúc project (10 phút)

Đọc:
- [README.md](README.md) - Tổng quan lộ trình
- [INDEX.md](INDEX.md) - Danh sách tất cả file
- [QUICK_START.md](QUICK_START.md) - Cách chạy code

**Mục đích**: Biết có gì trong project

---

## Bước 3️⃣: Bắt đầu Phase 1 (1-2 tuần)

### Ngày 1: Chạy tất cả file
```
01_fundamentals/
├── HelloWorld.java      ← Chạy đầu tiên!
├── Variables.java       ← Biến
├── Operators.java       ← Toán tử
├── IfElse.java         ← If/Else
├── Loops.java          ← Vòng lặp
├── Methods.java        ← Phương thức
├── Arrays.java         ← Mảng
└── Switch.java         ← Switch
```

Chạy từng file:
```bash
cd d:\Visual studio code\Basic-java
javac src/01_fundamentals/HelloWorld.java
java -cp src 01_fundamentals.HelloWorld
```

### Ngày 2-3: Đọc LESSON.md
Đọc [src/01_fundamentals/LESSON.md](src/01_fundamentals/LESSON.md)
- Hiểu mỗi khái niệm
- Xem ví dụ code
- So sánh với file `.java`

### Ngày 4-10: Làm EXERCISES.md
Làm [src/01_fundamentals/EXERCISES.md](src/01_fundamentals/EXERCISES.md)
- Bài tập 1-2: Biến & Toán tử
- Bài tập 3: If/Else
- Bài tập 4: Vòng lặp
- Bài tập 5: Phương thức
- Bài tập 6-8: Mini projects
- Challenges: Bonus

**Mục đích**: Hiểu và vận dụng các khái niệm cơ bản

---

## Bước 4️⃣: Chuyển sang Phase 2 (2-3 tuần)

Khi hoàn thành Phase 1:
```
02_oop_basics/
├── Person.java         ← Class & Object
├── BankAccount.java    ← Encapsulation
└── LESSON.md          ← Lý thuyết
```

Học:
1. Khái niệm Class & Object
2. Constructor
3. Encapsulation
4. Access Modifiers

**Mục đích**: Bước vào Object-Oriented Programming

---

## Bước 5️⃣: Tiếp tục các Phase khác (8-12 tuần)

| Phase | Nội dung | Thời gian |
|-------|---------|---------|
| 1 | Fundamentals | 1-2 tuần |
| 2 | OOP Basics | 2-3 tuần |
| 3 | OOP Advanced | 2-3 tuần |
| 4 | Collections | 2 tuần |
| 5 | Exceptions & I/O | 1 tuần |
| 6 | Advanced | 2 tuần |
| 7 | Mini Projects | 2-3 tuần |

---

## 🎯 Lộ trình học nhanh

### Dành cho người muốn học cấp tốc (4 tuần)
1. Tuần 1: Phase 1 (Fundamentals)
2. Tuần 2: Phase 2-3 (OOP)
3. Tuần 3: Phase 4-5 (Collections & Exceptions)
4. Tuần 4: Phase 6-7 (Advanced & Projects)

### Dành cho người học chậm (12 tuần)
Tuân theo lộ trình đề xuất ở trên

---

## 📝 Ghi chú quan trọng

### ✅ Nên làm
- ✏️ **Gõ tay tất cả code** - Không copy-paste
- 🏃 **Chạy code sau mỗi thay đổi** - Xem ngay output
- 💭 **Hiểu code trước khi gõ** - Đừng gõ mù quáng
- 📝 **Thêm comment** - Giải thích logic
- 🔁 **Lặp lại bài tập** - Cho đến khi thành thạo

### ❌ Không nên làm
- 🚫 Copy-paste code
- 🚫 Bỏ qua EXERCISES.md
- 🚫 Chỉ đọc mà không code
- 🚫 Chuyển Phase mà chưa hiểu

---

## 💡 Tips học hiệu quả

### 1. Học từng ngày
```
Tốt nhất: 30-60 phút/ngày, 5-6 ngày/tuần
Tránh: 8 tiếng 1 lần/tuần (sẽ quên)
```

### 2. Thực hành nhiều
```
Học = 20%
Làm bài tập = 80%
```

### 3. Hiểu trước, code sau
```
1. Đọc LESSON.md
2. Chạy code ví dụ
3. Sửa code ví dụ
4. Làm bài tập
5. Tự viết code mới
```

### 4. Debugger là bạn
- Dùng breakpoint
- Xem từng variable
- Hiểu code chạy như thế nào

### 5. Đừng nhớ, hãy hiểu
```
Nhớ lệnh: Quên nhanh ❌
Hiểu logic: Nhớ mãi ✅
```

---

## 🆘 Khi gặp vấn đề

### 1. Lỗi biên dịch (Compile Error)
- Đọc error message
- Tìm dòng lỗi (file:line)
- Kiểm tra: chữ cái, dấu chấm phẩy, ngoặc

### 2. Lỗi runtime (Runtime Error)
- Sử dụng debugger
- Thêm print statement
- Kiểm tra logic

### 3. Không hiểu khái niệm
- Đọc lại LESSON.md
- Chạy code ví dụ
- Sửa code để thấy sự thay đổi
- Viết vài bài tập thêm

### 4. Cần trợ giúp
- Kiểm tra [SETUP.md](SETUP.md)
- Tìm trên [Stack Overflow](https://stackoverflow.com/questions/tagged/java)
- Đọc [Oracle Java Docs](https://docs.oracle.com/javase/tutorial/)

---

## 📊 Kiểm tra tiến độ

### Sau Phase 1, bạn biết:
- [ ] Khai báo biến
- [ ] Sử dụng toán tử
- [ ] Viết if/else
- [ ] Dùng vòng lặp
- [ ] Viết phương thức
- [ ] Làm việc với mảng
- [ ] Giải quyết bài toán cơ bản

### Sau Phase 2, bạn biết:
- [ ] Tạo Class
- [ ] Tạo Object
- [ ] Viết Constructor
- [ ] Encapsulation
- [ ] Getter/Setter

### Sau Phase 7, bạn biết:
- [ ] Toàn bộ Java cơ bản
- [ ] OOP hoàn chỉnh
- [ ] Collections & Streams
- [ ] Exception Handling
- [ ] File I/O
- [ ] Viết ứng dụng thực tế

---

## 🚀 Tiếp theo sau khi hoàn thành

- 📱 **Học Android** (Mobile App Development)
- 🌐 **Học Spring Boot** (Web Development)
- 🛠️ **Học Design Patterns** (Code tốt)
- 📚 **Học Data Structures & Algorithms** (Phỏng vấn)

---

## 🎉 Chúc mừng!

Bạn đã bắt đầu hành trình học Java. Đây là bước đầu tiên của một journey dài nhưng rất thú vị.

**Hãy nhớ:**
- Không ai là thiên tài từ đầu
- Sai lầm là phần của học tập
- Persistence là chìa khóa
- Hãy tận hưởng quá trình!

---

**💪 Bắt đầu nào! Xem [SETUP.md](SETUP.md) để chuẩn bị môi trường!**
