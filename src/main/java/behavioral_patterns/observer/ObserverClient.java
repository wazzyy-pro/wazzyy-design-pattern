package behavioral_patterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/9
 */
public class ObserverClient {
    public static void main(String[] args) {

    }
}
// 主题接口
interface Subject {
    // 注册观察者
    void registerObserver(Observer observer);
    // 移除观察者
    void removeObserver(Observer observer);
    // 通知观察者
    void notifyObservers();
}
// 观察者接口（观察者）
interface Observer {
    // 更新方法
    void update(String message);
}
// 具体主题实现
class ConcreteSubject implements Subject {
    // 观察者列表
    private List<Observer> observers = new ArrayList<>();
    // 状态
    private String state;
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(state);
        }
    }

    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }
}

class ConcreteObserver implements Observer {
    @Override
    public void update(String message) {

    }
}