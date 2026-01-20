import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Window window = new Window();
        window.init();
    }

    public static void log(String message) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true));
            writer.write(message);
            writer.newLine();
            writer.close();
        } catch (IOException _) {
        }
    }
}