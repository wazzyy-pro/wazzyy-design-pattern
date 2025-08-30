package behavioral_patterns.strategy;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/9
 */
public class StrategyClient {
    public static void main(String[] args) {
        Context contextA = new Context(new ConcreteStrategyA());
        contextA.contextInterface();
        Context contextB = new Context(new ConcreteStrategyB());
        contextB.contextInterface();
    }
}

abstract class Strategy {
    public abstract void algorithmInterface();
}

class ConcreteStrategyA extends Strategy {
    @Override
    public void algorithmInterface() {
        System.out.println("Strategy A");
    }
}

class ConcreteStrategyB extends Strategy {
    @Override
    public void algorithmInterface() {
        System.out.println("Strategy B");
    }
}

class Context {
    private Strategy strategy;
    // 设置具体的策略
    public Context(Strategy strategy) {
        this.strategy = strategy;
    }
    // 执行策略
    public void contextInterface() {
        strategy.algorithmInterface();
    }
}