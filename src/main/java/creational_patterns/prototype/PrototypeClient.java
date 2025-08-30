package creational_patterns.prototype;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class PrototypeClient {
    public static void main(String[] args) {
        PrototypeDemo original = new ConcretePrototype("Original Data");
        PrototypeDemo clone = original.clone();
        System.out.println("Clone Data:" + ((ConcretePrototype)clone).getData());
    }
}

abstract class PrototypeDemo implements Cloneable {
    public abstract PrototypeDemo clone();
}

class ConcretePrototype extends PrototypeDemo {
    private final String data;

    public ConcretePrototype(String data) {
        this.data = data;
    }

    @Override
    public PrototypeDemo clone() {
        return new ConcretePrototype(this.data);
    }

    public String getData() {
        return data;
    }
}
