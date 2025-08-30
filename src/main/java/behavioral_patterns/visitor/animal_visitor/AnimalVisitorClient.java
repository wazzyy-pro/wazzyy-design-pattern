package behavioral_patterns.visitor.animal_visitor;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class AnimalVisitorClient {
    public static void main(String[] args) {
        Animal lion = new Lion();
        Animal elephant = new Elephant();
        Animal monkey = new Monkey();

        Visitor vet = new Vet();
        Visitor zookeeper = new Zookeeper();
        Visitor visitorPerson = new VisitorPerson();

        lion.accept(vet);
        lion.accept(zookeeper);
        lion.accept(visitorPerson);

        elephant.accept(vet);
        elephant.accept(zookeeper);
        elephant.accept(visitorPerson);

        monkey.accept(vet);
        monkey.accept(zookeeper);
        monkey.accept(visitorPerson);
    }
}

interface Animal {
    void accept(Visitor visitor);
}

class Lion implements Animal {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Elephant implements Animal {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Monkey implements Animal {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

interface Visitor {
    void visit(Animal animal);
}

class Vet implements Visitor {
    @Override
    public void visit(Animal animal) {
        System.out.println("Vet is checking " + animal.getClass().getSimpleName());
    }
}

class Zookeeper implements Visitor {
    @Override
    public void visit(Animal animal) {
        System.out.println("Zookeeper is feeding " + animal.getClass().getSimpleName());
    }
}

class VisitorPerson implements Visitor {
    @Override
    public void visit(Animal animal) {
        System.out.println("VisitorPerson is petting " + animal.getClass().getSimpleName());
    }
}