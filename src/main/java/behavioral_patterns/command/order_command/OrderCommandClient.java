package behavioral_patterns.command.order_command;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/11
 */
public class OrderCommandClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 命令接收者
        DrinkMaker drinkMaker = new DrinkMaker();
        int n = scanner.nextInt();
        scanner.nextLine();

        while (n-- > 0) {
            // 读取命令
            String drinkName = scanner.next();

            // 创建命令对象
            Command command = new OrderCommand(drinkName, drinkMaker);

            // 执行命令
            OrderMachine orderMachine = new OrderMachine();
            orderMachine.setCommand(command);
            orderMachine.executeOrder();
        }
        scanner.close();
    }
}

interface Command {
    void execute();
}
// 具体点餐命令类 - 点餐命令
class OrderCommand implements Command {
    private String drinkName;
    private DrinkMaker receiver;

    public OrderCommand(String drinkName, DrinkMaker receriver) {
        this.drinkName = drinkName;
        this.receiver = receriver;
    }

    @Override
    public void execute() {
        receiver.makeDrink(drinkName);
    }
}
// 接收者类 - 制作饮品
class DrinkMaker {
    public void makeDrink(String drinkName) {
        System.out.println(drinkName + " is ready!");
    }
}
// 调用者类 - 点餐机
class OrderMachine {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void executeOrder() {
        command.execute();
    }
}
