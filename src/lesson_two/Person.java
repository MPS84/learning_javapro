package lesson_two;

public class Person {
    enum Position {
        Engineer,
        Director,
        Manager
    }

    private final String name;
    private final Position position;
    private final int age;
    public Person(String name, Position position, int age) {
        this.name = name;
        this.position = position;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + "," + age + "," + position;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public Position getPosition() { return position; }
}
