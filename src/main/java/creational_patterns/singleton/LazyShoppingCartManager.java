package creational_patterns.singleton;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/30
 */
public class LazyShoppingCartManager {
    public static void main(String[] args) {
        LazyShoppingCart cart = LazyShoppingCart.getInstance();
        Scanner scanner = new Scanner(System.in);

        String inputLine;
        // 循环读取用户输入，直到用户输入"exit"
        while (scanner.hasNextLine()) {
            inputLine = scanner.nextLine();

            if ("exit".equalsIgnoreCase(inputLine)) {
                break;
            }

            String[] parts = inputLine.split(" ");

            if (parts.length == 2) {
                String itemName = parts[0];
                int quantity;

                try {
                    quantity = Integer.parseInt(parts[1]);
                    cart.addToCart(itemName, quantity);
                    cart.viewCart();
                } catch (NumberFormatException e) {
                    System.out.println("转换失败，请重新输入");
                }
            } else {
                System.out.println("输入格式不正确，请重新输入");
            }
        }
        scanner.close();
    }
}

class LazyShoppingCart {
    // 使用volatile关键字确保线程安全
    private static volatile LazyShoppingCart instance;
    private Map<String, Integer> cart;

    private LazyShoppingCart() {
        cart = new LinkedHashMap<>();
    }

    // 双重锁
    public static LazyShoppingCart getInstance() {
        if (instance == null) {
            synchronized (LazyShoppingCart.class) {
                if (instance == null) {
                    instance = new LazyShoppingCart();
                }
            }
        }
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
