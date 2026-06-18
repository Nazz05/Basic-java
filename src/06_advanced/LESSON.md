# 📖 LESSON - Phase 6: Advanced Topics

## Mục tiêu
Generics, Lambda, Streams, Multithreading.

---

## Generics

```java
public class Box<T> {
    private T item;
    
    public void put(T item) {
        this.item = item;
    }
    
    public T get() {
        return item;
    }
}

// Sử dụng
Box<String> stringBox = new Box<>();
stringBox.put("Hello");
```

---

## Lambda Expressions

```java
// Trước (Anonymous class)
button.setOnClickListener(new OnClickListener() {
    public void onClick(View v) {
        doSomething();
    }
});

// Sau (Lambda)
button.setOnClickListener(v -> doSomething());
```

---

## Streams

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

numbers.stream()
    .filter(n -> n > 2)
    .map(n -> n * 2)
    .forEach(System.out::println);  // 6, 8, 10
```
