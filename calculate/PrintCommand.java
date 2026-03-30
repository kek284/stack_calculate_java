package calculate;
public class PrintCommand implements Command{
    @Override 
    public void execute(Context context) {
        System.out.println(context.peek());
    }
}