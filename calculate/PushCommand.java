package calculate;
public class PushCommand implements Command, Argumentable {
    private String value;

    @Override
    public void setArgs(String[] args) {
        if (args.length != 2) throw new InvalidCommandException("PUSH requires 1 argument");
        value = args[1];
    }

    @Override 
    public void execute(Context context) {
        try {
            double val = Double.parseDouble(value);
            context.push(val);
        } catch (NumberFormatException e) {
            context.push(context.getValue(value));
        }
    }
}