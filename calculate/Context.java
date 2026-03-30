package calculate;

import java.util.Stack;
import java.util.Map;
import java.util.HashMap;


public class Context {
    private Stack<Double> stack;
    private Map<String, Double> map;

    public Context() {
        map = new HashMap<>();
        stack = new Stack<>();
    }

    public Double pop() {
    if (stack.isEmpty())
        throw new StackUnderflowException();
    return stack.pop();
    }

    public void push(Double value) {
        stack.push(value);
    }

    public Double peek() {
        return stack.peek();
    }

    public Double getValue(String name) {
        if (!map.containsKey(name))
            throw new RuntimeException("Unknown variable");
        return map.get(name);
    }

     public void define(String name,Double value) {
        map.put(name, value);
    }

    public String getStackSnapshot() {
        return stack.toString();
    }

    public int getStackSize() {
        return stack.size();
    }

}
