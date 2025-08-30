package creational_patterns.prototype;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class PrototypeRegistryClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShapeRegistry shapeRegistry = new ShapeRegistry();
        // 注册一个默认的形状
        shapeRegistry.registerShape("defaultRectangle", new Rectangle(10, 20, "red"));

        String input = scanner.nextLine();
        String[] parts = input.split(" ");
        if (parts.length == 3) {
            String color = parts[0];
            try {
                int width = Integer.parseInt(parts[1]);
                int height = Integer.parseInt(parts[2]);
                // 创建一个新的矩形
                Shape newRectangle = new Rectangle(height, width, color);
                shapeRegistry.registerShape("userRectangle", newRectangle);

                int num = scanner.nextInt();
                for (int i = 0; i < num; i++) {
                    Shape clonedShape = shapeRegistry.getShape("userRectangle");
                    if (clonedShape != null) {
                        System.out.println("Color:" + clonedShape.getColor()
                        + " Height:" + clonedShape.getHeight()
                        + " Width:" + clonedShape.getWidth());
                    } else {
                        System.out.println("在注册表中找不到形状");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("输入错误，请重新输入");
            }
        } else {
            System.out.println("输入格式错误");
        }
        scanner.close();
    }
}

abstract class Shape {
    protected int height;
    protected int width;
    protected String color;

    public Shape() {}

    public Shape(int height, int width, String color) {
        this.height = height;
        this.width = width;
        this.color = color;
    }

    public abstract Shape clone();

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

class Rectangle extends Shape {
    public Rectangle (int height, int width, String color) {
        super(height, width, color);
    }

    @Override
    public Shape clone() {
        return new Rectangle(this.getHeight(), this.getWidth(), this.getColor());
    }
}

class ShapeRegistry {
    private Map<String, Shape> shapeMap = new HashMap<>();

    public void registerShape(String shapeId, Shape shape) {
        shapeMap.put(shapeId, shape);
    }
    public Shape getShape(String shapeId) {
        Shape shape = shapeMap.get(shapeId);
        return shape != null ? shape.clone() : null;
    }
}
