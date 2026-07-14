package org.pancakelab.cafe.logging;

/**
 * TODO: Document this interface.
 */
public interface Logger {

    void info(String message);

    void info(String message, Object... args);

    void warn(String message);

    void error(String message);

    void error(String message, Throwable t);

}
