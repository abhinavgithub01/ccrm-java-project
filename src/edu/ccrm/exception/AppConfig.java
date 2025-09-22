/ FILE: src/edu/ccrm/config/AppConfig.java
package edu.ccrm.config;

/**
 * Demonstrates the Singleton design pattern.
 * This ensures that there is only one instance of AppConfig throughout the application.
 */
public class AppConfig {
    // 1. The single, private, static instance of the class
    private static AppConfig instance;
    private final String backupDirectory;
    public static final int MAX_CREDITS_PER_SEMESTER = 18;

    // 2. Private constructor to prevent anyone else from instantiating
    private AppConfig() {
        this.backupDirectory = "ccrm_system_backups";
    }

    // 3. Public static method to get the single instance of the class
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public String getBackupDirectory() {
        return backupDirectory;
    }
}
// END OF FILE: src/edu/ccrm/config/AppConfig.java