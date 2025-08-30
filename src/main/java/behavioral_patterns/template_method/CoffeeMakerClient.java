package behavioral_patterns.template_method;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/12
 */
public class CoffeeMakerClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNext()) {
            int coffeeType = scanner.nextInt();

            CoffeeMakerTemplate coffeeMaker = null;

            if (coffeeType == 1) {
                coffeeMaker = new AmericanCoffeeMaker();
            } else if (coffeeType == 2) {
                coffeeMaker = new LatteCoffeeMaker();
            } else {
                System.out.println("Invalid coffee type");
                continue;
            }
            coffeeMaker.makeCoffee();
        }
    }
}
// 抽象咖啡制作者
abstract class CoffeeMakerTemplate {
    private String coffeeName;

    public CoffeeMakerTemplate(String coffeeName) {
        this.coffeeName = coffeeName;
    }

    final void makeCoffee() {
        System.out.println("Making " + coffeeName + ":");
        grindCoffeeBeans();
        brewCoffee();
        addCondiments();
        System.out.println();
    }
    // 具体步骤由子类实现
    abstract void grindCoffeeBeans();
    abstract void brewCoffee();
    // 添加调料的默认实现
    void addCondiments() {
        System.out.println("Adding condiments");
    }
}
// 具体的美式咖啡类
class AmericanCoffeeMaker extends CoffeeMakerTemplate {
    public AmericanCoffeeMaker() {
        super("American Coffee");
    }

    @Override
    void grindCoffeeBeans() {
        System.out.println("Grinding coffee beans");
    }

    @Override
    void brewCoffee() {
        System.out.println("Brewing coffee");
    }
}
// 具体的拿铁咖啡类
class LatteCoffeeMaker extends CoffeeMakerTemplate {
    public LatteCoffeeMaker() {
        super("Latte Coffee");
    }

    @Override
    void grindCoffeeBeans() {
        System.out.println("Grinding coffee beans");
    }

    @Override
    void brewCoffee() {
        System.out.println("Brewing coffee");
    }

    @Override
    void addCondiments() {
        System.out.println("Adding milk");
        System.out.println("Adding condiments");
    }
}