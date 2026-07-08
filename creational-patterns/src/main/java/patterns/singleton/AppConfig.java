package patterns.singleton;

/**
 * SINGLETON — "Only one boss in the office."
 *
 * Problem:  You need exactly ONE shared instance (config, logger, connection pool).
 * Trick:    Hide the constructor; expose one global access point.
 *
 * Memory hook: Think of a single remote control for the whole TV.
 */
public class AppConfig {

    // 1. The only instance (eager = created at class load — simple & thread-safe)
    private static final AppConfig INSTANCE = new AppConfig();

    private String appName = "MyApp";
    private String theme = "light";

    // 2. Private constructor — nobody else can say "new AppConfig()"
    private AppConfig() {
    }

    // 3. Global door to the single instance
    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public String getAppName() {
        return appName;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getTheme() {
        return theme;
    }

    @Override
    public String toString() {
        return "AppConfig{appName='" + appName + "', theme='" + theme + "'}";
    }
}
