package calculate;

public class AddCommand implements Command {
    @Override
    public void execute(Context context) {
        Double x = context.pop();
        Double y = context.pop();
        context.push(x + y);
    }
}