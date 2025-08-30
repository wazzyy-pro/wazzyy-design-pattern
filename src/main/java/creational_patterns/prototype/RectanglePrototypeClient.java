package creational_patterns.prototype;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class RectanglePrototypeClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        for (int i = 0; i < N; i++) {
            String color = scanner.next();
            int width = scanner.nextInt();
            int height = scanner.nextInt();

            Prototype originalRectangle = new RectanglePrototype(color, width, height);

            Prototype clonedRectangle = originalRectangle.clone();
            System.out.println(clonedRectangle.getDetails());
        }
    }
}

abstract class Prototype implements Cloneable {
    public abstract Prototype clone();
    public abstract String getDetails();

    public Prototype clonePrototype() {
        try {
            return (Prototype) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}

class RectanglePrototype extends Prototype {
    private String color;
    private int width;
    private int height;

    public RectanglePrototype(String color, int width, int height) {
        this.color = color;
        this.width = width;
        this.height = height;
    }

    @Override
    public Prototype clone() {
        return clonePrototype();
    }

    @Override
    public String getDetails() {
        return "Color: " + color + ", Width: " + width + ", Height: " + height;
    }
}
