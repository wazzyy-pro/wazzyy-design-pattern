package creational_patterns.factory_method;

import jdk.internal.org.objectweb.asm.tree.MultiANewArrayInsnNode;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/31
 */
public class ShapeClient {

    public static void main(String[] args) {
        CircleShapeFactory circleShapeFactory = new CircleShapeFactory();
        SquareShapeFactory squareShapeFactory = new SquareShapeFactory();
        Shape circle = circleShapeFactory.createShape();
        Shape square = squareShapeFactory.createShape();
        circle.draw();
        square.draw();
    }
}

interface Shape {
    void draw();
}

class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Circle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Square");
    }
}

interface ShapeFactory {
    Shape createShape();
}

class CircleShapeFactory implements ShapeFactory {
    @Override
    public Shape createShape() {
        return new Circle();
    }
}

class SquareShapeFactory implements ShapeFactory {
    @Override
    public Shape createShape() {
        return new Square();
    }
}
