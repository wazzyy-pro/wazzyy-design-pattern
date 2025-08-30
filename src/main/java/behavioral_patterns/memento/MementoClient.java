package behavioral_patterns.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/11
 */
public class MementoClient {
    public static void main(String[] args) {
        // 创建发起人对象
        Originator originator = new Originator();
        originator.setState("State 1");
        // 创建管理者对象
        Caretaker caretaker = new Caretaker();
        // 保存当前状态
        caretaker.addMemento(originator.createMemento());
        // 修改状态
        originator.setState("State 2");
        // 再次保存当前状态
        caretaker.addMemento(originator.createMemento());
        // 恢复到先前状态
        originator.restoreFromMemento(caretaker.getMemento(0));

        System.out.println("Current State: " + originator.getState());
    }
}
// 发起人
class Originator {
    private String state;

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
    // 创建备忘录对象
    public Memento createMemento() {
        return new Memento(state);
    }
    // 通过备忘录对象恢复状态
    public void restoreFromMemento(Memento memento) {
        state = memento.getState();
    }
}
// 备忘录
class Memento {
    private String state;
    // 保存发起人的状态
    public Memento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}
// 管理者
class Caretaker {
    private List<Memento> mementos = new ArrayList<>();

    public void addMemento(Memento memento) {
        mementos.add(memento);
    }

    public Memento getMemento(int index) {
        return mementos.get(index);
    }
}
