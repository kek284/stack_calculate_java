package calculate;

public class DefineCommand implements Command, Argumentable {

    private String name;
    private String value;
    
    @Override
    public void setArgs(String[] args) {
        if (args.length != 3) throw new InvalidCommandException("DEFINE requires 2 argument");
        this.name = args[1];
        this.value = args[2];
        
    }

    @Override
    public void execute(Context context) { //Для Engine
        double number = Double.parseDouble(value);
        context.define(name, number);
    }
}