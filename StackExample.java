import java.util.LinkedList;

class MyStack<T> extends LinkedList<T> {

    public MyStack() {
        super();
    }

    public void push(T item) {
        super.addFirst(item);
    }

    public T pop() {
        return super.removeFirst();
    }

    public boolean isEmpty() {
        return super.isEmpty();
    }

    public int size() {
        return super.size();
    }
}

public class StackExample{
    public static void main(String[] args) {
        MyStack<Integer> stack = new MyStack<>();
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}