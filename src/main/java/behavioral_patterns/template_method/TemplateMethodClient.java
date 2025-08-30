package behavioral_patterns.template_method;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/12
 */
public class TemplateMethodClient {
    public static void main(String[] args) {
        AbstractClass concreteTemplate = new ConcreteClass();
        concreteTemplate.templateMethod();
    }
}

abstract class AbstractClass {
    public final void templateMethod() {
        step1();
        step2();
        step3();
    }
    protected abstract void step1();
    protected abstract void step2();
    protected abstract void step3();
}

class ConcreteClass extends AbstractClass {
    @Override
    protected void step1() {
        System.out.println("step 1 ");
    }

    @Override
    protected void step2() {
        System.out.println("step 2 ");
    }
    @Override
    protected void step3() {
        System.out.println("step 3 ");
    }
}