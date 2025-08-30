package creational_patterns.abstract_factory;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/7/31
 */
public class FurnitureFactoryClient {
    public static void main(String[] args) {
        FurnitureFactory modernFactory = new ModernFactory();
        Chair modernChair = modernFactory.createChair();
        modernChair.sit();
        Bed modernBed = modernFactory.createBed();
        modernBed.lie();
        FurnitureFactory classicFactory = new ClassicFactory();
        Chair classicChair = classicFactory.createChair();
        classicChair.sit();
        Bed classicBed = classicFactory.createBed();
        classicBed.lie();
    }
}

interface Chair {
    void sit();
}
interface Bed {
    void lie();
}
class ModernChair implements Chair {
    @Override
    public void sit() {
        System.out.println("sit on modern chair");
    }
}
class ClassicChair implements Chair {
    @Override
    public void sit() {
        System.out.println("sit on classic chair");
    }
}
class ModernBed implements Bed {
    @Override
    public void lie() {
        System.out.println("lie on modern bed");
    }
}
class ClassicBed implements Bed {
    @Override
    public void lie() {
        System.out.println("lie on classic bed");
    }
}

abstract class FurnitureFactory {
    abstract Chair createChair();
    abstract Bed createBed();
}

class ModernFactory extends FurnitureFactory {
    @Override
    Chair createChair() {
        return new ModernChair();
    }

    @Override
    Bed createBed() {
        return new ModernBed();
    }
}

class ClassicFactory extends FurnitureFactory {
    @Override
    Chair createChair() {
        return new ClassicChair();
    }

    @Override
    Bed createBed() {
        return new ClassicBed();
    }
}