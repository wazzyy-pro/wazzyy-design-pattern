package creational_patterns.factory_method;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/31
 */
public class BlockClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 创建生产系统
        BlockFactorySystem factorySystem = new BlockFactorySystem();
        // 读取生产次数
        int productionCount = scanner.nextInt();
        scanner.nextLine();
        // 读取每次生产的积木类型和数量
        for (int i = 0; i < productionCount; i++) {
            String[] productionInfo = scanner.nextLine().split(" ");
            String blockType = productionInfo[0];
            int quantity = Integer.parseInt(productionInfo[1]);

            if ("Circle".equals(blockType)) {
                factorySystem.produceBlocks(new CircleBlockFactory(), quantity);
            } else if ("Square".equals(blockType)) {
                factorySystem.produceBlocks(new SquareBlockFactory(), quantity);
            } else {
                System.out.println("输入错误");
            }
        }
    }
}

interface Block {
    void produce();
}

class CircleBlock implements Block {
    @Override
    public void produce() {
        System.out.println("Circle Block");
    }
}

class SquareBlock implements Block {
    @Override
    public void produce() {
        System.out.println("Square Block");
    }
}

interface BlockFactory {
    Block createBlock();
}

class CircleBlockFactory implements BlockFactory {
    @Override
    public Block createBlock() {
        return new CircleBlock();
    }
}

class SquareBlockFactory implements BlockFactory {
    @Override
    public Block createBlock() {
        return new SquareBlock();
    }
}

class BlockFactorySystem {
    private List<Block> blocks = new ArrayList<>();

    public void produceBlocks(BlockFactory factory, int quantity) {
        for (int i = 0; i < quantity; i++) {
            Block block = factory.createBlock();
            blocks.add(block);
            block.produce();
        }
    }

    public List<Block> getBlocks() {
        return blocks;
    }
}
