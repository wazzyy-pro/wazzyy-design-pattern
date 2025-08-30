package behavioral_patterns.command.command_factory;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/11
 */
public class CommandFactoryClient {
    public static void main(String[] args) {

    }
}

interface Command {
    void execute();
}

class OrderCommand implements Command {
    private String drinkName;
    private DrinkMaker receiver;

    public OrderCommand(String drinkName, DrinkMaker receiver) {
        this.drinkName = drinkName;
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.makeDrink(drinkName);
    }
}

class DrinkMaker {
    public void makeDrink(String drinkName) {
        System.out.println("Making " + drinkName);
    }
}

class OrderMachine {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void executeOrder() {
        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command to execute");
        }
    }
}

class CommandFactory {
    private DrinkMaker drinkMaker;

    public CommandFactory(DrinkMaker drinkMaker) {
        this.drinkMaker = drinkMaker;
    }

    public Command createCommand(String drinkName) {
        return new OrderCommand(drinkName, drinkMaker);
    }
}