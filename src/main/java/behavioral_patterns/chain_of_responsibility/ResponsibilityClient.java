package behavioral_patterns.chain_of_responsibility;

/**
 * @Description
 * @Author wazzyy
 * @Date 2025/8/13
 */
public class ResponsibilityClient {
    public static void main(String[] args) {
        Handler handler1 = new ConcreteHandler();
        Handler handler2 = new ConcreteHandler();

        handler1.setNextHandler(handler2);

        Request request = new Request(false);
        handler1.handleRequest(request);
    }
}

interface Handler {
    // 处理请求的方法
    void handleRequest(Request request);
    // 设置下一个处理者的方法
    void setNextHandler(Handler nextHandler);
}

class ConcreteHandler implements Handler {
    private Handler nextHandler;

    @Override
    public void handleRequest(Request request) {
        if (canHandle(request)) {
            System.out.println("request handled");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("request cannot be handled");
        }
    }

    @Override
    public void setNextHandler(Handler nextHandler) {

    }

    private boolean canHandle(Request request) {
        return request.getCanHandle();
    }
}

class Request {
    private Boolean canHandle;
    public Request (Boolean canHandle) {
        this.canHandle = canHandle;
    }
    public Boolean getCanHandle() {
        return canHandle;
    }
}