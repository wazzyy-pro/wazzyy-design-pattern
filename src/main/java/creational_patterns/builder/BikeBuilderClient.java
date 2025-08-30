package creational_patterns.builder;

import java.util.Scanner;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/1
 */
public class BikeBuilderClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        scanner.nextLine();

        BikeDirector director = new BikeDirector();

        int validCount = 0;
        while (validCount < N) {
            String bikeType = scanner.nextLine();
            BikeBuilder builder;

            if ("mountain".equals(bikeType)) {
                builder = new MountainBikeBuilder();
            } else if ("road".equals(bikeType)) {
                builder = new RoadBikeBuilder();
            } else {
                System.out.println("类型不存在");
                continue;
            }

            Bike bike = director.construct(builder);
            System.out.println(bike);
            validCount++;
        }
    }
}

class Bike {
    private String frame;
    private String tires;
    public void setFrame(String frame) {
        this.frame = frame;
    }
    public void setTires(String tires) {
        this.tires = tires;
    }
    @Override
    public String toString() {
        return frame + " " + tires;
    }
}

interface BikeBuilder {
    void buildFrame();
    void buildTires();
    Bike getResult();
}

class MountainBikeBuilder implements BikeBuilder {
    private Bike bike;

    public MountainBikeBuilder() {
        this.bike = new Bike();
    }

    @Override
    public void buildFrame() {
        bike.setFrame("Aluminum Frame");
    }

    @Override
    public void buildTires() {
        bike.setTires("Knobby Tires");
    }

    @Override
    public Bike getResult() {
        return bike;
    }
}

class RoadBikeBuilder implements BikeBuilder {
    private Bike bike;

    public RoadBikeBuilder() {
        this.bike = new Bike();
    }

    @Override
    public void buildFrame() {
        bike.setFrame("Carbon Frame");
    }

    @Override
    public void buildTires() {
        bike.setTires("Slim Tires");
    }

    @Override
    public Bike getResult() {
        return bike;
    }
}

class BikeDirector {
    public Bike construct(BikeBuilder builder) {
        builder.buildFrame();
        builder.buildTires();
        return builder.getResult();
    }
}
