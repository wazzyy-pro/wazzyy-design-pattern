package behavioral_patterns.command;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/11
 */
public class CommandClient {
    public static void main(String[] args) {
        Receiver receiver = new Receiver();
        Command command = new ConcreteCommand(receiver);
        Invoker invoker = new Invoker();

        invoker.setAndExcuteCommand(command);
        invoker.executeCommandsInQueue();
        invoker.undoLastCommand();
        invoker.executeCommandsInQueue();
    }
}
// 命令接口
interface Command {
    void execute();
    void undoExcute();
}
// 具体命令实现类
class ConcreteCommand implements Command {
    private final Receiver receiver;

    public ConcreteCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.action();
    }

    @Override
    public void undoExcute() {
        receiver.undoAction();
    }
}
// 接受者类
class Receiver {
    public void action() {
        System.out.println("Receiver action");
    }

    public void undoAction() {
        System.out.println("Receiver undoAction");
    }
}
//// 调用者类
//class Invoker {
//    private final Command command;
//
//    public Invoker(Command command) {
//        this.command = command;
//    }
//
//    public void executeCommand() {
//        command.execute();
//    }
//}

//
class Invoker {
    // 命令队列
    private Queue<Command> commandQueue;
    // 撤销栈
    private Stack<Command> undoStack;

    public Invoker() {
        this.commandQueue = new LinkedList<>();
        this.undoStack = new Stack<>();
    }
    // 设置命令并执行
    public void setAndExcuteCommand(Command command) {
        command.execute();
        commandQueue.offer(command);
        undoStack.push(command);
    }
    // 撤销上一个命令
    public void undoLastCommand() {
        if (!undoStack.isEmpty()) {
            Command lastCommand = undoStack.pop();
            lastCommand.undoExcute();
            commandQueue.remove(lastCommand);
        } else {
            System.out.println("No command to undo");
        }
    }
    // 执行队列中的所有命令
    public void executeCommandsInQueue() {
        for (Command command : commandQueue) {
            command.execute();
        }
    }
}