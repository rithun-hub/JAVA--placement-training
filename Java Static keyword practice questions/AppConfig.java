public class AppConfig {

    static String appName;
    static String version;
    static int maxSessions;

    // Static Block
    static {

        appName = "CALL PRO";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Application Configuration Loaded!");
        System.out.println("----------------------------");
    }

    static void displayConfig() {

        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static void checkVersion(String requiredVersion) {

        if (version.equals(requiredVersion)) {
            System.out.println("Version " + requiredVersion + " is supported.");
        } 
        else {
            System.out.println("Version " + requiredVersion + " is not supported.");
        }
    }

    public static void main(String[] args) {

        AppConfig.displayConfig();

        System.out.println("----------------------------");

        AppConfig.checkVersion("2.0");
        AppConfig.checkVersion("3.0");
    }
}