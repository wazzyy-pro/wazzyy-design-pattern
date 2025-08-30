package creational_patterns.factory_method;

import java.lang.reflect.Constructor;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/31
 *
 */
public class ReflectBlockClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        BlocksFactory factory = new BlocksFactoryImpl();

        for (int n = 0; n < N; n++) {
            String type = scanner.next();
            int num = scanner.nextInt();

            String className = "creational_patterns.factory_method."
                    + type.substring(0, 1).toUpperCase() + type.substring(1) + "Blocks";
            try {
                blocks block = factory.createBlocks((Class<blocks>) Class.forName(className), type, num);
                if (block != null) {
                    block.blockPrint(type, num);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        scanner.close();
    }
}

abstract class BlocksFactory {
    public abstract blocks createBlocks(Class<blocks> c, String str, int num);
}

class BlocksFactoryImpl extends BlocksFactory {
    @Override
    public blocks createBlocks(Class<blocks> c, String str, int num) {
        try {
            Constructor<blocks> constructor = c.getConstructor(String.class, int.class);
            return constructor.newInstance(str, num);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

interface blocks {
    void blockPrint(String str, int num);
}

class CircleBlocks implements blocks {
    private String str;
    private int num;

    public CircleBlocks(String str, int num) {
        this.str = str;
        this.num = num;
    }

    @Override
    public void blockPrint(String str, int num) {
        for (int i = 0; i < num; i++) {
            System.out.println(str + "Block");
        }
    }
}

class SquareBlocks implements blocks {
    private String str;
    private int num;

    public SquareBlocks(String str, int num) {
        this.str = str;
        this.num = num;
    }

    @Override
    public void blockPrint(String str, int num) {
        for (int i = 0; i < num; i++) {
            System.out.println(str + "Block");
        }
    }
}