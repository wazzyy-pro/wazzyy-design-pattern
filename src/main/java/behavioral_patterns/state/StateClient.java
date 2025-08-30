package behavioral_patterns.state;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class StateClient {
    public static void main(String[] args) {
        Context context = new Context();

        State state1 = new ConcreteState1();
        State state2 = new ConcreteState2();

        context.setState(state1);
        context.request();

        context.setState(state2);
        context.request();
    }
}

interface State {
    void handle();
}

class ConcreteState1 implements State {
    @Override
    public void handle() {
        System.out.println("ConcreteState1");
    }
}

class ConcreteState2 implements State {
    @Override
    public void handle() {
        System.out.println("ConcreteState2");
    }
}

class Context {
    private State currentState;

    public void setState(State state) {
        this.currentState = state;
    }

    public void request() {
        currentState.handle();
    }
}