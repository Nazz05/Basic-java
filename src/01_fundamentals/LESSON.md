# 📖 LESSON - Phase 1: Nhập môn Java

## Mục tiêu
Hiểu các khái niệm cơ bản nhất của Java để bắt đầu lập trình.

---

## 1️⃣ Hello World - Chương trình đầu tiên
**File**: `HelloWorld.java`

Java là ngôn ngữ **compiled** (biên dịch), không phải **interpreted** (thông dịch).

### Cấu trúc cơ bản:
```java
public class ClassName {
    public static void main(String[] args) {
        // Code viết ở đây
    }
}
```

### Khái niệm:
- `public` - Ai cũng có thể truy cập
- `class` - Lớp (container cho code)
- `static` - Phương thức thuộc lớp, không cần object
- `void` - Không trả về giá trị
- `String[] args` - Tham số dòng lệnh

---

## 2️⃣ Biến và Kiểu Dữ Liệu
**File**: `Variables.java`

Biến là nơi lưu trữ dữ liệu. Mỗi biến có:
- **Tên** - Định danh
- **Kiểu** - Loại dữ liệu
- **Giá trị** - Dữ liệu thực tế

### Kiểu dữ liệu nguyên thủy:

| Kiểu | Kích thước | Ví dụ | Phạm vi |
|------|-----------|-------|--------|
| `byte` | 1 byte | 127, -128 | -128 to 127 |
| `short` | 2 bytes | 1000 | -32,768 to 32,767 |
| `int` | 4 bytes | 100000 | Rất lớn |
| `long` | 8 bytes | 1000000000L | Cực lớn |
| `float` | 4 bytes | 3.14f | Số thập phân |
| `double` | 8 bytes | 3.14159 | Chính xác hơn |
| `boolean` | 1 byte | true/false | Đúng/Sai |
| `char` | 2 bytes | 'A', '中' | Ký tự Unicode |

### Quy tắc đặt tên:
- ✅ Bắt đầu bằng chữ hoặc `_`
- ✅ Chỉ dùng chữ, số, `_`
- ✅ CamelCase: `firstName`, `birthYear`
- ❌ Không dùng từ khóa Java

---

## 3️⃣ Toán Tử
**File**: `Operators.java`

### Toán tử số học:
```java
+ (Cộng)
- (Trừ)
* (Nhân)
/ (Chia)
% (Modulo - dư)
```

### Toán tử so sánh (trả về boolean):
```java
==  (Bằng)
!=  (Khác)
>   (Lớn hơn)
<   (Nhỏ hơn)
>=  (Lớn hơn hoặc bằng)
<=  (Nhỏ hơn hoặc bằng)
```

### Toán tử logic:
```java
&&  (AND - cả hai đều đúng)
||  (OR - ít nhất một đúng)
!   (NOT - đảo ngược)
```

### Toán tử gán:
```java
=    (Gán)
+=   (Cộng vào)
-=   (Trừ đi)
*=   (Nhân với)
/=   (Chia cho)
```

### Toán tử tăng/giảm:
```java
++   (Tăng 1)
--   (Giảm 1)
```

---

## 4️⃣ Điều kiện (If/Else)
**File**: `IfElse.java`

Dùng để quyết định chạy code nào dựa trên điều kiện.

### Cấu trúc:
```java
if (điều_kiện) {
    // Chạy nếu đúng
} else if (điều_kiện_2) {
    // Chạy nếu điều kiện 1 sai, điều kiện 2 đúng
} else {
    // Chạy nếu tất cả sai
}
```

### Ternary Operator:
```java
condition ? value_if_true : value_if_false
```

---

## 5️⃣ Vòng Lặp
**File**: `Loops.java`

Dùng để chạy code nhiều lần.

### For loop:
```java
for (int i = 0; i < 5; i++) {
    // Chạy 5 lần (0, 1, 2, 3, 4)
}
```

### While loop:
```java
while (condition) {
    // Chạy khi điều kiện đúng
}
```

### Do-While loop:
```java
do {
    // Chạy ít nhất 1 lần
} while (condition);
```

### Break & Continue:
```java
break;      // Thoát vòng lặp
continue;   // Bỏ qua lần lặp hiện tại
```

---

## 6️⃣ Phương thức (Methods)
**File**: `Methods.java`

Phương thức là một khối code có tên mà ta có thể gọi lại nhiều lần.

### Cấu trúc:
```java
[access_modifier] [static] return_type methodName(parameter_list) {
    // Code
    return value;  // Nếu return_type không phải void
}
```

### Ví dụ:
```java
public static int add(int a, int b) {
    return a + b;
}

// Gọi
int result = add(5, 3);
```

### Return type:
- `void` - Không trả về gì
- `int`, `double`, `String` - Trả về giá trị đó
- `boolean` - Trả về true/false

---

## 🎯 Tóm tắt
✅ Biến lưu trữ dữ liệu
✅ Toán tử thao tác dữ liệu
✅ If/else để ra quyết định
✅ Vòng lặp để lặp lại
✅ Phương thức để tổ chức code

---

## 📝 Cách học
1. Đọc file `.java` tương ứng
2. Chạy và xem output
3. Sửa code và thử lại
4. Làm bài tập trong `EXERCISES.md`
