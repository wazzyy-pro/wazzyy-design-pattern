package behavioral_patterns.memento;

import java.util.Scanner;
import java.util.Stack;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/12
 */
public class CounterMementoClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Counter counter = new Counter();
        // 处理计数器应用的输入
        while (scanner.hasNext()) {
            String operation = scanner.next();
            switch (operation) {
                case "Increment":
                    counter.increment();
                    break;
                case "Decrement":
                    counter.decrement();
                    break;
                case "Undo":
                    counter.undo();
                    break;
                case "Redo":
                    counter.redo();
                    break;
            }
            // 输出当前计数器的值
            System.out.println(counter.getValue());
        }
        scanner.close();
    }
}

class CounterMemento {
    private int value;

    public CounterMemento(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

class Counter {
    private int value;
    private Stack<CounterMemento> undoStack = new Stack<>();
    private Stack<CounterMemento> redoStack = new Stack<>();

    public void increment() {
        redoStack.clear();
        undoStack.push(new CounterMemento(value));
        value++;
    }

    public void decrement() {
        redoStack.clear();
        undoStack.push(new CounterMemento(value));
        value--;
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(new CounterMemento(value));
            value = undoStack.pop().getValue();
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(new CounterMemento(value));
            value = redoStack.pop().getValue();
        }
    }

    public int getValue() {
        return value;
    }
}