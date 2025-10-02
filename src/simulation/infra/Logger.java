package simulation.infra;

public class Logger {
    public static void info(String msg) {
        System.out.println("[INFO] " + msg);
    }

    public static void warn(String msg) {
        System.out.println("[WARN] " + msg);
    }

    public static void error(String msg, Exception e) {
        System.out.println("[ERROR] " + msg + " : " + e.getMessage());
    }
}
