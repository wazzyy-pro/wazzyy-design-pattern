package behavioral_patterns.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/9
 */
public class ClockObserverClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        Clock clock = new Clock();
        // 注册学生观察者
        for (int i = 0; i < N; i++) {
            String studentName = scanner.next();
            clock.registerObserver(new Student(studentName));
        }
        // 读取时钟更新册数
        int updates = scanner.nextInt();
        // 模拟时钟每隔一个小时更新一次
        for (int i = 0; i < updates; i++) {
            clock.tick();
        }
    }
}
// 时间观察者接口
interface TimeObserver {
    void update(int hour);
}
// 时间主题接口
interface TimeSubject {
    void registerObserver(TimeObserver observer);
    void removeObserver(TimeObserver observer);
    void notifyObservers();
}
// 具体主题实现
class Clock implements TimeSubject {
    private List<TimeObserver> observers = new ArrayList<>();
    private int hour = 0;

    @Override
    public void registerObserver(TimeObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TimeObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (TimeObserver observer : observers) {
            observer.update(hour);
        }
    }

    public void tick() {
        // 模拟时间推移
        hour = (hour + 1) % 24;
        notifyObservers();
    }
}

class Student implements TimeObserver {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public void update(int hour) {
        System.out.println(name + " " + hour);
    }
}
