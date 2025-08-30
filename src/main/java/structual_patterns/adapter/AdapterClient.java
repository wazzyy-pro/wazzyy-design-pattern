package structual_patterns.adapter;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class AdapterClient {
    public static void main(String[] args) {
        Target target = new Adapter(new Adaptee());
        target.request();
    }
}
// 目标接口
interface Target {
    void request();
}
// 被适配者类
class Adaptee {
    void specificRequest() {
        System.out.println("Specific request");
    }
}
// 适配器类
class Adapter implements Target {
    // 持有一个被适配者实例
    private final Adaptee adaptee;

    public Adapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void request() {
        // 调用被适配者类的方法
        adaptee.specificRequest();
    }
}
