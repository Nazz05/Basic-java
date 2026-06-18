# 📖 LESSON - Phase 3: OOP Nâng cao

## Mục tiêu
Hiểu Inheritance, Polymorphism, và Abstraction.

---

## 1️⃣ Inheritance (Kế thừa)

```java
public class Animal {
    public String name;
    public void eat() {
        System.out.println(name + " đang ăn");
    }
}

public class Dog extends Animal {
    public void bark() {
        System.out.println(name + " kêu: Gâu gâu!");
    }
}
```

### Lợi ích:
- Reuse code
- Tổ chức logic
- Dễ bảo trì

---

## 2️⃣ Polymorphism (Đa hình)

Cùng một method, khác nhau cách thực hiện:

```java
Animal dog = new Dog();
Animal cat = new Cat();

dog.eat();  // Dog ăn theo cách của Dog
cat.eat();  // Cat ăn theo cách của Cat
```

---

## 3️⃣ Abstraction (Trừu tượng)

```java
public abstract class Shape {
    public abstract void draw();
}

public class Circle extends Shape {
    public void draw() {
        System.out.println("Vẽ hình tròn");
    }
}
```

**File**: `LESSON.md` sẽ chi tiết hơn
