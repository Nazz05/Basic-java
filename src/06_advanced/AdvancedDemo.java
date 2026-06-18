import java.util.Arrays;
import java.util.List;

// Ví dụ tổng hợp cho Phase 6: Advanced Topics
public class AdvancedDemo {
    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.put("Java");
        System.out.println("Box chứa: " + box.get());

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10)
                .forEach(System.out::println);
    }
}

class Box<T> {
    private T item;

    public void put(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }
}
