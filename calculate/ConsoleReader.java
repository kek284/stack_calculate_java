package calculate;

import java.util.Scanner;

public class ConsoleReader {
    public static void read() {
        Scanner scanner = new Scanner(System.in);
        Engine engine = new Engine();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            engine.processLine(line);
        }
    }
}