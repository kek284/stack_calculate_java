package calculate;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Factory {
    private static Map<String, String> commands = new HashMap<>();

    static {
        try {
            Properties prop = new Properties();

            InputStream is = Factory.class.getResourceAsStream("commands.properties");
            if (is == null) {
                throw new RuntimeException("commands.properties not found");
            }

            prop.load(is);

            for (String key : prop.stringPropertyNames()) {
                commands.put(key, prop.getProperty(key));
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load commands config: " + e.getMessage());
        }
        
    }

    public static Command createCommand(String line) {
        if (line.trim().isEmpty() || line.trim().startsWith("#")) return null;

        String[] words = line.split("\\s+");
        String cmdName = words[0];

        String className = commands.get(cmdName);

        if (className == null) {
            throw new InvalidCommandException("Unknown command: " + cmdName);
        }
        try {
            Class<?> clazz = Class.forName(className);
            Command command = (Command) clazz.getDeclaredConstructor().newInstance();

            if (command instanceof Argumentable) {
                ((Argumentable) command).setArgs(words);
            }
            return command;
        }
        catch (Exception e) {
        throw new RuntimeException("Error crating command" + e.getMessage());
        }
    }

}