// Ví dụ tổng hợp cho Phase 3: OOP nâng cao

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " đang ăn");
    }

    void makeSound() {
        System.out.println(name + " phát ra âm thanh");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " kêu: Gâu gâu!");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " kêu: Meo meo!");
    }
}

abstract class Shape {
    abstract void draw();
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Vẽ hình tròn");
    }
}

public class OOPAdvancedDemo {
    public static void main(String[] args) {
        Animal dog = new Dog("Milo");
        Animal cat = new Cat("Luna");

        dog.eat();
        dog.makeSound();
        cat.eat();
        cat.makeSound();

        Shape shape = new Circle();
        shape.draw();
    }
}
