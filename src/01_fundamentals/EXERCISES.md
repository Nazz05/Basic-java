# 📝 EXERCISES - Phase 1: Nhập môn Java

Hoàn thành các bài tập dưới đây. Ghi nhớ: **Hãy gõ tay, đừng copy-paste!**

---

## 📌 Bài tập 1: Biến và Output
**Mục tiêu**: Hiểu biến và System.out.println()

### Bài 1.1: Thông tin cá nhân
Viết chương trình in ra:
- Tên của bạn
- Tuổi của bạn
- Thành phố nơi bạn sống
- Chiều cao (với số thập phân)

```
Output mong muốn:
Tên: [Tên bạn]
Tuổi: [Số tuổi]
Thành phố: [Tên thành phố]
Chiều cao: [Số cm]m
```

### Bài 1.2: Tính toán cơ bản
Viết chương trình:
1. Khai báo 3 biến số: num1 = 10, num2 = 20, num3 = 30
2. In ra tổng, hiệu, tích, thương
3. In ra trung bình cộng

---

## 📌 Bài tập 2: Toán tử
**Mục tiêu**: Thực hành toán tử

### Bài 2.1: Kiểm tra số chẵn/lẻ
Viết chương trình:
1. Khai báo biến number = 17
2. Dùng modulo (%) để kiểm tra xem nó chẵn hay lẻ
3. In ra kết quả

### Bài 2.2: So sánh 3 số
Viết chương trình:
1. Khai báo 3 biến: a = 5, b = 10, c = 7
2. In ra kết quả của các phép so sánh:
   - a > b
   - b > c
   - a == c
   - a < b && b < c (AND)
   - a > b || b > c (OR)

---

## 📌 Bài tập 3: If/Else
**Mục tiêu**: Luyện điều kiện

### Bài 3.1: Xếp loại điểm
Viết chương trình:
1. Khai báo điểm: score = 75
2. In ra xếp loại:
   - >= 80: "Giỏi"
   - >= 60: "Khá"
   - >= 50: "Trung bình"
   - < 50: "Yếu"

### Bài 3.2: Kiểm tra tuổi
Viết chương trình:
1. Khai báo biến age
2. Kiểm tra:
   - age < 13: "Em bé"
   - age < 20: "Tuổi teen"
   - age < 60: "Người lớn"
   - >= 60: "Người già"

### Bài 3.3: Tính giá vé xem phim
Viết chương trình với giá cơ bản = 100k:
1. Nếu tuổi < 5: Miễn phí
2. Nếu tuổi < 12: Giảm 30%
3. Nếu tuổi < 65: Giá bình thường
4. Nếu tuổi >= 65: Giảm 20%

---

## 📌 Bài tập 4: Vòng lặp
**Mục tiêu**: Hiểu vòng lặp

### Bài 4.1: In từ 1 đến 10
Viết 3 chương trình in từ 1 đến 10 dùng:
- For loop
- While loop
- Do-while loop

### Bài 4.2: Bảng cửu chương
In bảng cửu chương 7 (7×1 đến 7×10)

### Bài 4.3: Tính tổng
Viết chương trình tính:
- Tổng từ 1 đến 100
- Tổng các số chẵn từ 1 đến 50
- Tổng các số lẻ từ 1 đến 50

### Bài 4.4: Tìm số nguyên tố
In ra tất cả số nguyên tố từ 1 đến 30
(Gợi ý: số nguyên tố chỉ chia hết cho 1 và chính nó)

### Bài 4.5: Hình chữ nhật sao
In ra hình chữ nhật 5×3:
```
★ ★ ★ ★ ★
★ ★ ★ ★ ★
★ ★ ★ ★ ★
```

---

## 📌 Bài tập 5: Phương thức
**Mục tiêu**: Viết và gọi phương thức

### Bài 5.1: Phương thức cơ bản
Viết các phương thức:
1. `greetUser()` - In "Xin chào người dùng"
2. `printNumber(int n)` - In số n
3. `add(int a, int b)` - Trả về a + b
4. `isEven(int n)` - Trả về true nếu n chẵn

### Bài 5.2: Phương thức toán học
Viết các phương thức:
1. `calculateArea(double radius)` - Tính diện tích hình tròn (πr²)
2. `calculatePerimeter(double radius)` - Tính chu vi (2πr)
3. `power(int base, int exp)` - Tính base^exp

### Bài 5.3: Phương thức với nhiều tham số
Viết phương thức:
1. `printThreeTimes(String text)` - In 3 lần
2. `findMax(int a, int b, int c)` - Trả về số lớn nhất
3. `findMin(int a, int b, int c)` - Trả về số nhỏ nhất

---

## 🎓 Bài tập tổng hợp

### Bài tập 6: Mini Calculator
Viết chương trình:
1. Yêu cầu nhập 2 số (a, b)
2. Yêu cầu nhập phép tính (+, -, *, /)
3. Tính toán và in kết quả

Gợi ý: Sử dụng if/else hoặc switch

### Bài tập 7: Quản lý điểm sinh viên
Viết chương trình:
1. Lưu 5 điểm của một sinh viên
2. Tính điểm trung bình
3. Tính điểm cao nhất, thấp nhất
4. In xếp loại

### Bài tập 8: Đoán số
Viết trò chơi đoán số:
1. Máy tính "nghĩ" một số từ 1 đến 100 (dùng `(int)(Math.random() * 100) + 1`)
2. Người chơi đoán số đó
3. In "Lớn hơn", "Nhỏ hơn", hoặc "Đúng rồi!"

---

## ⭐ Thử thách (Challenge)

### Challenge 1: Tam giác Pascal
In tam giác Pascal 5 hàng:
```
    1
   1 1
  1 2 1
 1 3 3 1
1 4 6 4 1
```

### Challenge 2: Tìm Fibonacci
In 10 số Fibonacci đầu tiên (0, 1, 1, 2, 3, 5, 8, ...)

### Challenge 3: Kiểm tra Palindrome
Viết phương thức kiểm tra một số có phải Palindrome không
(Ví dụ: 121, 1331, 12321)

---

## 💡 Hints
- Dùng `System.in.read()` để đọc input (sẽ học chi tiết ở Phase 5)
- `Math.random()` để tạo số ngẫu nhiên
- `Math.PI` là hằng số π
- Luôn ghi comment để giải thích code

---

**Khi hoàn thành Phase 1, bạn sẽ hiểu: Biến, Kiểu dữ liệu, Toán tử, Điều kiện, Vòng lặp, Phương thức. Đó là nền tảng để học OOP! 🚀**
