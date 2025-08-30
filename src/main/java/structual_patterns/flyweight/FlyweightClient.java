package structual_patterns.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/9
 */
public class FlyweightClient {
    public static void main(String[] args) {
        FlyweightFactory factory = new FlyweightFactory();
        // 获取或创建享元对象，并传递外部状态
        Flyweight flyweight1 = factory.getFlyweight("A");
        flyweight1.operation("External State 1");
        Flyweight flyweight2 = factory.getFlyweight("B");
        flyweight2.operation("External State 2");
        Flyweight flyweight3 = factory.getFlyweight("A");
        flyweight3.operation("External State 3");
    }
}
// 定义享元接口
interface Flyweight {
    // 操作外部状态
    void operation(String externalState);
}
// 实现具体享元类
class ConcreteFlyweight implements Flyweight {
    // 内部状态
    private String intrinsicState;

    public ConcreteFlyweight(String intrinsicState) {
        this.intrinsicState = intrinsicState;
    }

    @Override
    public void operation(String externalState) {
        System.out.println("内部状态：" + intrinsicState + " 外部状态：" + externalState);
    }
}
// 创建享元工厂类，当用户请求一个Flyweight时，享元工厂会提供一个已经创建的实例或创建一个新实例
class FlyweightFactory {
    private Map<String, Flyweight> flyweights = new HashMap<>();

    public Flyweight getFlyweight(String key) {
        if (!flyweights.containsKey(key)) {
            flyweights.put(key, new ConcreteFlyweight(key));
        }
        return flyweights.get(key);
    }
}