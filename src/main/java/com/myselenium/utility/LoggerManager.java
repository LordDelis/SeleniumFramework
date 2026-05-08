package com.myselenium.utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class LoggerManager {

    //This method returns a logger instance for the provided class
    public static Logger getLogs(Class<?> clazz) {
        return LogManager.getLogger();
    }
}
