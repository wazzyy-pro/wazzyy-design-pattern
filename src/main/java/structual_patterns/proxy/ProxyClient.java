package structual_patterns.proxy;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class ProxyClient {
    public static void main(String[] args) {
        Subject proxy = new Proxy();
        proxy.request();
    }
}

interface Subject {
    void request();
}

class RealSubject implements Subject {
    @Override
    public void request() {
        System.out.println("RealSubject handles the request.");
    }
}

class Proxy implements Subject {
    private RealSubject realSubject;

    @Override
    public void request() {
        if (realSubject == null) {
            realSubject = new RealSubject();
        }
        // 调用真实主题的方法
        realSubject.request();
        System.out.println("I am proxy");
    }
}
