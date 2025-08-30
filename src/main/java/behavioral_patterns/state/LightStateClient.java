package behavioral_patterns.state;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class LightStateClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();

        Light light = new Light();

        for (int i = 0; i < n; i++) {
            String command = scanner.nextLine().trim();
            // 根据输入修改灯的状态
            switch (command) {
                case "ON":
                    light.setState(new OnState());
                    break;
                case "OFF":
                    light.setState(new OffState());
                    break;
                case "BLINK":
                    light.setState(new BlinkState());
                    break;
                default:
                    System.out.println("Invalid command: " + command);
                    break;
            }
            System.out.println(light.performOperation());
        }
    }
}

interface LightState {
    String handle();
}

class OnState implements LightState {
    @Override
    public String handle() {
        return "Light is ON";
    }
}

class OffState implements LightState {
    @Override
    public String handle() {
        return "Light is OFF";
    }
}

class BlinkState implements LightState {
    @Override
    public String handle() {
        return "Light is Blinking";
    }
}

class Light {
    private LightState state;

    public Light() {
        // 初始状态为关闭
        this.state = new OffState();
    }

    public void setState(LightState state) {
        this.state = state;
    }

    public String performOperation() {
        return state.handle();
    }
}