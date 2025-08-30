package structual_patterns.decorator;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/2
 */
public class DecoratorClient {
    public static void main(String[] args) {
        // 创建具体组件
        Component concreteComponent = new ConcreteComponent();
        // 使用具体装饰者包装具体组件
        Decorator decorator = new ConcreteDecorator(concreteComponent);

        decorator.operation();
    }
}

interface Component {
    void operation();
}

class ConcreteComponent implements Component {
    @Override
    public void operation() {
        System.out.println("ConcreteComponent operation");
    }
}

abstract class Decorator implements Component {
    protected Component component;

    public Decorator(Component component) {
        this.component = component;
    }

    @Override
    public void operation() {
        component.operation();
    }
}

class ConcreteDecorator extends Decorator {
    public ConcreteDecorator(Component component) {
        // 调用父类Decorator的构造方法，将component对象传递给父类
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("Before operation");
        // 调用父类Decorator的operation方法，实际会调用被装饰组件的operation方法
        super.operation();
        System.out.println("After operation");
    }
}
