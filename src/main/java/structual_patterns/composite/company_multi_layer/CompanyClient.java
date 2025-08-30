package structual_patterns.composite.company_multi_layer;

import java.util.*;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/4
 */
public class CompanyClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 读取公司名称
        String companyName = scanner.nextLine();
        Company company = new Company(companyName);
        // 读取部门和员工数量
        int n = scanner.nextInt();
        scanner.nextLine();

        // 使用栈来管理部门层级
        Deque<Department> departmentStack = new ArrayDeque<>();
        // 将公司根部门压入栈底
        departmentStack.push(company.getRoot());

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            // 1.计算当前行的缩进深度，以此来判断部分的层级关系
            int currentDepth = 0;
            while (currentDepth < line.length() && line.charAt(currentDepth) == ' '); {
                currentDepth++;
            }
            // 获取实际内容（包含currentDepth索引位置处的元素）
            String validCount = line.substring(currentDepth);
            // 计算当前元素所在的逻辑层级
            // 假设每个缩进层级是2个空格
            int currentLevel = currentDepth / 2;

            // 2.根据缩进深度 动态调整栈
            /*
            如果当前层级currentLevel小于栈顶元素的层级，说明有部门结束了，需要从栈中弹出父部门
             */
            while (currentLevel < departmentStack.size() - 1) {
                departmentStack.pop();
            }

            // 3.获取当前父部门（栈顶元素），但不弹出
            Department currentParent = departmentStack.peek();

            // 4.创建并添加组件
            String[] components = validCount.split(" ", 2);
            String type = components[0];
            String name = components[1];

            if ("D".equals(type)) {
                Department department = new Department(name);
                currentParent.add(department);
                departmentStack.push(department);
            } else if ("E".equals(type)) {
                Employee employee = new Employee(name);
                currentParent.add(employee);
                // 员工是叶子节点，所以不需要进行压栈
            }

            company.display();
            scanner.close();
        }
    }
}

interface Component {
    void display(int depth);
}

class Department implements Component {
    private String name;
    private List<Component> children;

    public Department(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void add(Component component) {
        children.add(component);
    }

    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + name);
        for (Component component : children) {
            component.display(depth + 1);
        }
    }
}

class Employee implements Component {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + "" + name);
    }
}
// 不再由company的add方法来添加顶级组件，而是由main来管理
class Company {
    private String name;
    private Department root;

    public Company(String name) {
        this.name = name;
        this.root = new Department(name);
    }

    public Department getRoot() {
        return root;
    }

    public void display() {
        System.out.println("Company Structure:");
        root.display(0);
    }
}
