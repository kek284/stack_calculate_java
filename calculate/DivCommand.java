package calculate;
public class DivCommand implements Command {
    @Override
    public void execute(Context context) {
        Double x = context.pop();
        Double y = context.pop();
        context.push(y / x);
    }
}