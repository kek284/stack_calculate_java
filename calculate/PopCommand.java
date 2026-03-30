package calculate;
public class PopCommand implements Command {
    @Override
    public void execute(Context context) {
        context.pop();
    }
}