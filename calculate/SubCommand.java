package calculate;
public class SubCommand implements Command {
    @Override
    public void execute(Context context) {
        Double x = context.pop();
        Double y = context.pop();
        context.push(y - x);
    }
}