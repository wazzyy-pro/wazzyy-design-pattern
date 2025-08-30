package structual_patterns.proxy;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/2
 */
public class HomeClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HomePurchase buyerProxy = new HomeAgentProxy();

        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int area = scanner.nextInt();
            buyerProxy.requestPurchase(area);
        }
        scanner.close();
    }
}
// 抽象主题
interface HomePurchase {
    void requestPurchase(int area);
}
// 真实主题
class HomeBuyer implements HomePurchase {
    @Override
    public void requestPurchase(int area) {
        System.out.println("YES");
    }
}
// 代理类
class HomeAgentProxy implements HomePurchase {
    private HomePurchase homeBuyer = new HomeBuyer();

    @Override
    public void requestPurchase(int area) {
        if (area > 100) {
            homeBuyer.requestPurchase(area);
        } else {
            System.out.println("NO");
        }
    }
}
