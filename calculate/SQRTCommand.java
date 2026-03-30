package calculate;

public class SQRTCommand implements Command {
    @Override
    public void execute(Context context) {
        Double x = context.pop();
        context.push(Math.sqrt(x));
    }
}