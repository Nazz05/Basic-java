# 📖 LESSON - Phase 4: Collections & Data Structures

## Mục tiêu
Hiểu ArrayList, HashMap, HashSet, Queue,...

---

## ArrayList - Dynamic Array

```java
import java.util.ArrayList;

ArrayList<String> fruits = new ArrayList<>();
fruits.add("Táo");
fruits.add("Chuối");

for (String fruit : fruits) {
    System.out.println(fruit);
}
```

---

## HashMap - Key-Value Pairs

```java
import java.util.HashMap;

HashMap<String, Integer> ages = new HashMap<>();
ages.put("Bạn", 25);
ages.put("Tôi", 30);

System.out.println(ages.get("Bạn"));  // 25
```

---

## HashSet - Unique Values

```java
import java.util.HashSet;

HashSet<String> colors = new HashSet<>();
colors.add("Đỏ");
colors.add("Xanh");
colors.add("Đỏ");  // Trùng, sẽ không thêm

System.out.println(colors.size());  // 2
```
