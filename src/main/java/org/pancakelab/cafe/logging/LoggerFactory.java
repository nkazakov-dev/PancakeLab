package org.pancakelab.cafe.logging;

/**
 * TODO: Document this class.
 */
public class LoggerFactory {

    public static Logger getLogger(Class<?> clazz) {
        return new ConsoleLogger(clazz.getSimpleName());
    }

    public static Logger getLogger(String name) {
        return new ConsoleLogger(name);
    }

    private record ConsoleLogger(String name) implements Logger {

        @Override
        public void info(final String message) {
            System.out.println("[INFO] [" + name + "] " + message);
        }

        @Override
        public void info(final String message, final Object... args) {
            System.out.println("[INFO] [" + name + "] " + String.format(message, args));
        }

        @Override
        public void warn(final String message) {
            System.out.println("[WARN] [" + name + "] " + message);
        }

        @Override
        public void error(final String message) {
            System.out.println("[ERROR] [" + name + "] " + message);
        }

        @Override
        public void error(final String message, final Throwable t) {
            System.out.println("[ERROR] [" + name + "] " + message);
            t.printStackTrace(System.out);
        }
    }
}
