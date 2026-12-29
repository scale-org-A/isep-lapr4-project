package infrastructure;


public class Application {

    public static final String VERSION = "0.1.0";
    public static final String COPYRIGHT = "(C) 2025, Bitmasters";

    private static final AppSettings SETTINGS = new AppSettings();

    public static AppSettings settings() {
        return SETTINGS;
    }

    private Application() {
        // private visibility to ensure singleton & utility
    }
}
