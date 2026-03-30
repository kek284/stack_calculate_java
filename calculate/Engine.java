package calculate;

import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class Engine {
   private Context context;

   private static Logger logger = Logger.getLogger(Engine.class.getName());

    static {
        try {
            FileHandler fh = new FileHandler("calculator.log", true); // лог в файл
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
            logger.setUseParentHandlers(false); // чтобы не выводить в консоль
        } catch (Exception e) {
            System.err.println("Logger init failed: " + e.getMessage());
        }
    }

   public Engine() {
      this.context = new Context();
   }
   public void processLine(String line) {
         logger.info("Processing line: " + line);
         try {
            Command cmd = Factory.createCommand(line);
            if (cmd != null) {
                cmd.execute(context);
                logger.info("Stack after execution: " + context.getStackSnapshot());
            }
         } catch (RuntimeException e) {
            logger.warning("Error executing command: " + e.getMessage());
         }
      }
}
   
