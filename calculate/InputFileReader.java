package calculate;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class InputFileReader {
    public static void read(String fileName) {
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(fileName));
            String line;
            Engine engine = new Engine();
            while ((line = reader.readLine()) != null) {
                engine.processLine(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file" + e.getMessage());
        }finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Ошибка закрытия файла");
                }
            }
        }
    }
}