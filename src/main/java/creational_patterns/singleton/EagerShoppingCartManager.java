package creational_patterns.singleton;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/30
 */
public class EagerShoppingCartManager {
    public static void main(String[] args) {
        EagerShoppingCart cart = EagerShoppingCart.getInstance();
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入商品名称和数量（输入'quit'退出）");

        while (true) {
            String input = scanner.nextLine();
            if ("quit".equals(input)) {
                break;
            }

            String[] parts = input.split(" ");
            if (parts.length == 2) {
                try {
                    String itemName = parts[0];
                    int quantity = Integer.parseInt(parts[1]);
                    cart.addToCart(itemName, quantity);
                    System.out.println("已添加到购物车");
                } catch (NumberFormatException e) {
                    System.out.println("数量必须是数字，请重新输入");
                }
            } else {
                System.out.println("输入格式错误，请按照'商品名称 数量'的格式输入，输入'quit'退出");
            }

            System.out.println("请输入商品名称和数量（输入'quit'退出）:");
        }
        // 输出购物车内容
        System.out.println("购物车内容：");
        cart.viewCart();
    }
}

class EagerShoppingCart {
    // 饿汉模式实现单例
    private static final EagerShoppingCart instance = new EagerShoppingCart();
    // 购物车存储商品和数量的映射
    private Map<String, Integer> cart;
    // 私有构造函数
    private EagerShoppingCart() {
        cart = new LinkedHashMap<>();
    }
    // 获取购物车实例
    public static EagerShoppingCart getInstance() {
        return instance;
    }
    // 添加商品到购物车
    public void addToCart(String itemName, int quantity) {
        cart.put(itemName, cart.getOrDefault(itemName, 0) + quantity);
    }
    // 查看购物车
    public void viewCart() {
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}

