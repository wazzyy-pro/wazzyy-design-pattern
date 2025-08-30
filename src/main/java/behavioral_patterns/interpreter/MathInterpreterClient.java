package behavioral_patterns.interpreter;

import java.util.Scanner;
import java.util.Stack;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class MathInterpreterClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MathContext context = new MathContext();

        // 处理用户输入的数学表达式
        while (scanner.hasNextLine()) {
            String userInput = scanner.nextLine();
            MathExpression expression = parseExpression(userInput);
            if (expression != null) {
                context.pushExpression(expression);
                System.out.println(expression.interpret());
            } else {
                System.out.println("Invalid expression.");
            }
        }
        scanner.close();
    }

    private static MathExpression parseExpression(String userInput) {
        try {
            Stack<MathExpression> expressionStack = new Stack<>();
            char[] tokens = userInput.toCharArray();

            for (int i = 0; i < tokens.length; i++) {
                char token = tokens[i];

                if (Character.isDigit(token)) {
                    expressionStack.push(new NumberExpression(Character.getNumericValue(token)));
                    // 如果下一个字符不是数字，且栈中有两个以上的元素，说明可以进行运算
                    if (i + 1 < tokens.length && !Character.isDigit(tokens[i + 1]) && expressionStack.size() >= 2) {
                        MathExpression right = expressionStack.pop();
                        MathExpression left = expressionStack.pop();
                        char operator = tokens[i + 1];

                        if (operator == '+') {
                            expressionStack.push(new AddExpression(left, right));
                        } else if (operator == '*') {
                            expressionStack.push(new MultiplyExpression(left, right));
                        }
                        // 跳过下一个字符，因为已经处理过了
                        i++;
                    }
                } else {
                    return null;
                }
            }
            return expressionStack.pop();
        } catch (Exception e) {
            return null;
        }
    }
}

interface MathExpression {
    int interpret();
}
// 终结符表达式 - 数字
class NumberExpression implements MathExpression {
    private int number;

    public NumberExpression(int number) {
        this.number = number;
    }

    @Override
    public int interpret() {
        return number;
    }
}
// 非终结符表达式 - 加法
class AddExpression implements MathExpression {
    private MathExpression left;
    private MathExpression right;

    public AddExpression(MathExpression left, MathExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}
// 非终结符表达式 - 乘法
class MultiplyExpression implements MathExpression {
    private MathExpression left;
    private MathExpression right;

    public MultiplyExpression(MathExpression left, MathExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() * right.interpret();
    }
}
// 上下文类
class MathContext {
    private Stack<MathExpression> expressionStack = new Stack<>();

    public void pushExpression(MathExpression expression) {
        expressionStack.push(expression);
    }

    public MathExpression popExpression() {
        return expressionStack.pop();
    }
}