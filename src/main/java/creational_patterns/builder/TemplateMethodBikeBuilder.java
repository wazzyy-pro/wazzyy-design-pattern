package creational_patterns.builder;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class TemplateMethodBikeBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int num = scanner.nextInt();
            scanner.nextLine();
            Director1 director = new Director1();

            for (int i = 0; i < num; i++) {
                String type = scanner.nextLine().toLowerCase().trim();
                Bicycle bicycle;
                if ("mountain".equals(type)) {
                    bicycle = director.getMountainBicycle();
                } else if ("road".equals(type)) {
                    bicycle = director.getRoadBicycle();
                } else {
                    System.out.println("类型不存在");
                    continue;
                }
                bicycle.maker();
            }
        } catch (Exception e) {
            System.out.println("输入错误");
        } finally {
            scanner.close();
        }
    }
}

abstract class Bicycle {
    private ArrayList<String> fittingsList = new ArrayList<>();
    // 选用不同配件的方法
    protected void useAluminumFrame(){}
    protected void useKnobbyTires(){}
    protected void useCarbonFrame(){}
    protected void userSlimTires(){}
    // 设置配件列表
    public final void setFittingsList(ArrayList<String> list) {
        this.fittingsList = list;
    }

    public void maker() {
       for (String fitting : fittingsList) {
           switch (fitting) {
               case "useAluminumFrame":
                   useAluminumFrame();
                   break;
               case "useKnobbyTires":
                   useKnobbyTires();
                   break;
               case "useCarbonFrame":
                   useCarbonFrame();
                   break;
               case "userSlimTires":
                   userSlimTires();
                   break;
               default:
                   System.out.println("不清楚的配件：" + fitting + "，请重新输入");
           }
       }
    }
}

class MountainBicycle extends Bicycle {
    @Override
    protected void useAluminumFrame() {
        System.out.println("Aluminum Frame");
    }
    @Override
    protected void useKnobbyTires() {
        System.out.println("Knobby Tires");
    }
}

class RoadBicycle extends Bicycle {
    @Override
    protected void useCarbonFrame() {
        System.out.println("Carbon Frame");
    }
    @Override
    protected void userSlimTires() {
        System.out.println("Slim Tires");
    }
}

interface Builder1 {
    void setFittingList(ArrayList<String> list);
    Bicycle getBicycle();
}

class MountainBicycleBuilder implements Builder1 {
    private MountainBicycle mountainBicycle = new MountainBicycle();
    @Override
    public void setFittingList(ArrayList<String> list) {
        mountainBicycle.setFittingsList(list);
    }
    @Override
    public Bicycle getBicycle() {
        return mountainBicycle;
    }
}

class RoadBicycleBuilder implements Builder1 {
    private RoadBicycle roadBicycle = new RoadBicycle();
    @Override
    public void setFittingList(ArrayList<String> list) {
        roadBicycle.setFittingsList(list);
    }
    @Override
    public Bicycle getBicycle() {
        return roadBicycle;
    }
}

class Director1 {
    private ArrayList<String> arrayList = new ArrayList<>();
    private MountainBicycleBuilder mountainBicycleBuilder = new MountainBicycleBuilder();
    private RoadBicycleBuilder roadBicycleBuilder = new RoadBicycleBuilder();

    public MountainBicycle getMountainBicycle() {
        arrayList.clear();
        arrayList.add("useAluminumFrame");
        arrayList.add("useKnobbyTires");
        mountainBicycleBuilder.setFittingList(arrayList);
        return (MountainBicycle) mountainBicycleBuilder.getBicycle();
    }
    public RoadBicycle getRoadBicycle() {
        arrayList.clear();
        arrayList.add("useCarbonFrame");
        arrayList.add("userSlimTires");
        roadBicycleBuilder.setFittingList(arrayList);
        return (RoadBicycle) roadBicycleBuilder.getBicycle();
    }
}
