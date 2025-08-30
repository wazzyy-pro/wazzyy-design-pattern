package creational_patterns.singleton;

/**
 * @Description
 * 饿汉模式
 * 实例在类加载时就被创建
 * @Author wazzyy
 * @Date 2025/7/30
 */
public class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();
    private EagerSingleton() {
        // 私有构造方法，防止外部实例化
    }
    public static EagerSingleton getInstance() {
        return instance;
    }
}
