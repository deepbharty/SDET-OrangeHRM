package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtils {

    // Private constructor to prevent object creation
    private LoggerUtils() {
    }

    // Generic-safe logger method
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}