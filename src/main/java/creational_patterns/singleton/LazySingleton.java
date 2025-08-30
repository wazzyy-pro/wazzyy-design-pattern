package creational_patterns.singleton;

/**
 * @Description
 * 懒汉模式
 * 第一次使用时才创建
 * @Author wazzyy
 * @Date 2025/7/30
 */
public class LazySingleton {
    private static LazySingleton instance;
    private LazySingleton() {
        // 私有构造方法，防止外部实例化
    }
    // 使用了同步关键字来确保线程安全，可能会影响性能
    public static synchronized LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }

    // 使用双重检查锁来提高性能
    public static synchronized LazySingleton getInstanceDoubleLock() {
        if (instance == null) {
            // 只有第一次创建实例需要进入同步块
            synchronized (LazySingleton.class) {
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}
