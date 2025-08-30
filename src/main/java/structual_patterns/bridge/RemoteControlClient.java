package structual_patterns.bridge;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/2
 */
public class RemoteControlClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < N; i++) {
            String[] input = scanner.nextLine().split(" ");
            int brand = Integer.parseInt(input[0]);
            int operation = Integer.parseInt(input[1]);

            TV tv = null;
            if (brand == 1) {
                tv = new SonyTV();
            } else if (brand == 2) {
                tv = new TCLTV();
            }

            RemoteControl remoteControl = null;
            if (operation == 1) {
                remoteControl = new PowerOperation(tv);
            } else if (operation == 2) {
                remoteControl = new OffOperation(tv);
            } else if (operation == 3) {
                remoteControl = new ChannelSwitchOperation(tv);
            }

            remoteControl.performOperation();
        }

        scanner.close();
    }
}

interface TV {
    void turnOn();
    void turnOff();
    void switchChannel();
}

class SonyTV implements TV {
    @Override
    public void turnOn() {
        System.out.println("Sony TV is ON");
    }
    @Override
    public void turnOff() {
        System.out.println("Sony TV is OFF");
    }
    @Override
    public void switchChannel() {
        System.out.println("Switching Sony TV channel");
    }
}

class TCLTV implements TV {
    @Override
    public void turnOn() {
        System.out.println("TCL TV is ON");
    }
    @Override
    public void turnOff() {
        System.out.println("TCL TV is OFF");
    }
    @Override
    public void switchChannel() {
        System.out.println("Switching TCL TV channel");
    }
}

abstract class RemoteControl {
    protected TV tv;

    public RemoteControl(TV tv) {
        this.tv = tv;
    }

    abstract void performOperation();
}

class PowerOperation extends RemoteControl {
    public PowerOperation(TV tv) {
        super(tv);
    }

    @Override
    void performOperation() {
        tv.turnOn();
    }
}

class OffOperation extends RemoteControl {
    public OffOperation(TV tv) {
        super(tv);
    }

    @Override
    void performOperation() {
        tv.turnOff();
    }
}

class ChannelSwitchOperation extends RemoteControl {
    public ChannelSwitchOperation(TV tv) {
        super(tv);
    }

    @Override
    void performOperation() {
        tv.switchChannel();
    }
}
