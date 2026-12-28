
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Demonstrates logging messages to a file.
 */
public class AppLogger {

    private static final Logger logger =
            Logger.getLogger(AppLogger.class.getName());

    public static void main(String[] args) {

        try {
            FileHandler fileHandler =
                    new FileHandler("app.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setLevel(Level.INFO);

            logger.info("Starting process...");
            logger.info("Step completed");

            fileHandler.close();

        } catch (IOException e) {
            System.err.println("Logging setup failed: " + e.getMessage());
        }
    }
}
