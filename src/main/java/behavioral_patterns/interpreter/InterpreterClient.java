package behavioral_patterns.interpreter;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class InterpreterClient {
    public static void main(String[] args) {
        Context context = new Context();

        Expression expression = new NonTerminalExpression(
                new TerminalExpression(1),
                new TerminalExpression(2)
        );

        int result = expression.interpret();
        System.out.println("Result: " + result);
    }
}
// 抽象表达式接口
interface Expression {
    int interpret();
}
// 终结符表达式
class TerminalExpression implements Expression {
    private int value;

    public TerminalExpression(int value) {
        this.value = value;
    }

    @Override
    public int interpret() {
        return value;
    }
}
// 非终结符表达式
class NonTerminalExpression implements Expression {
    private Expression left;
    private Expression right;

    public NonTerminalExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}
// 上下文
class Context {
    // 存储一些全局信息或状态
}