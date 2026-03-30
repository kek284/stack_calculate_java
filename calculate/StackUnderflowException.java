package calculate;


public class StackUnderflowException extends CalculatorException {
    public StackUnderflowException() {
        super("Not enough elements in stack");
    }
}