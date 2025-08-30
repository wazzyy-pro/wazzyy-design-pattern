package behavioral_patterns.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/11
 */
public class MediatorClient {
    public static void main(String[] args) {
        // 创建中介者
        Mediator mediator = new ConcreteMediator();
        // 创建同事对象
        Colleague colleague1 = new ConcreteColleague1(mediator);
        Colleague colleague2 = new ConcreteColleague2(mediator);
        // 注册同事对象到中介者
        mediator.register(colleague1);
        mediator.register(colleague2);

        colleague1.send("I am God");
        colleague2.send("U are dog");
    }
}

abstract class Mediator {
    abstract void register(Colleague colleague);

    abstract void send(String message, Colleague colleague);
}

class ConcreteMediator extends Mediator {
    private List<Colleague> colleagues = new ArrayList<>();


    @Override
    void register(Colleague colleague) {
        colleagues.add(colleague);
    }

    @Override
    void send(String message, Colleague colleague) {
        for (Colleague c : colleagues) {
            // 排除发送消息的同事对象
            if (c != colleague) {
                c.receive(message, colleague);
            }
        }
    }
}

abstract class Colleague {
    // 维护一个中介者
    protected Mediator mediator;

    public Colleague(Mediator mediator) {
        this.mediator = mediator;
    }
    // 发送消息
    public abstract void send(String message);
    // 接收消息
    public abstract void receive(String message, Colleague colleague);
}

class ConcreteColleague1 extends Colleague {
    public ConcreteColleague1(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    @Override
    public void receive(String message, Colleague colleague) {
        System.out.println("ConcreteColleague1 received: " + message + " from " + colleague.getClass().getSimpleName());
    }
}

class ConcreteColleague2 extends Colleague {
    public ConcreteColleague2(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    @Override
    public void receive(String message, Colleague colleague) {
        System.out.println("ConcreteColleague2 received: " + message + " from " + colleague.getClass().getSimpleName());
    }
}
