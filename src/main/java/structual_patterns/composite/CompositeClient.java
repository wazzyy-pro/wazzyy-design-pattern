package structual_patterns.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/4
 */
public class CompositeClient {
    public static void main(String[] args) {
        Leaf leaf = new Leaf();
        Composite composite = new Composite();
        composite.add(leaf);

        composite.operation();
    }
}
// 组件接口
interface Component {
    void operation();
}
// 叶子节点
class Leaf implements Component {
    @Override
    public void operation() {
        System.out.println("Leaf operation");
    }
}
// 组合节点：包含叶子节点的操作行为
class Composite implements Component {
    private List<Component> components = new ArrayList<>();

    public void add(Component component) {
        components.add(component);
    }

    public void remove(Component component) {
        components.remove(component);
    }

    @Override
    public void operation() {
        System.out.println("Composite operation");
        for (Component component : components) {
            component.operation();
        }
    }
}
