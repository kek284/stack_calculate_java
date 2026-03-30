//java -cp . calculate.Main input.txt
// javac calculate/*.java

package calculate;

public class Main {

    public static void main(String[] args) {

    if (args.length == 1) {
        InputFileReader.read(args[0]);
    } else {
        ConsoleReader.read();
    }
}
}