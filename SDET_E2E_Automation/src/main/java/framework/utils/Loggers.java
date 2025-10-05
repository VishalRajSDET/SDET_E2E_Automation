package framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;

public class Loggers {
    private static final Logger logger = LogManager.getLogger(Loggers.class);

    public static void info(String message) {
        logger.info(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void error(String message, IOException e) {
        logger.error(message);
    }

    public static void fatal(String message) {
        logger.fatal(message);
    }
}
