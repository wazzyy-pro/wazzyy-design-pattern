package structual_patterns.facade;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/2
 */
public class FacadeClient {
    public static void main(String[] args) {
        Facade facade = new Facade();

        facade.facadeOperation();
    }
}

class SubsystemA {
    public void operationA() {
        System.out.println("SubsystemA operation");
    }
}
class SubsystemB {
    public void operationB() {
        System.out.println("SubsystemB operation");
    }
}
class SubsystemC {
    public void operationC() {
        System.out.println("SubsystemC operation");
    }
}

class Facade {
    private SubsystemA subsystemA;
    private SubsystemB subsystemB;
    private SubsystemC subsystemC;

    public Facade() {
        this.subsystemA = new SubsystemA();
        this.subsystemB = new SubsystemB();
        this.subsystemC = new SubsystemC();
    }

    public void facadeOperation() {
        subsystemA.operationA();
        subsystemB.operationB();
        subsystemC.operationC();
    }
}