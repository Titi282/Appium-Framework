package drivers;

public class DriverManagerFactory {

    public static DriverManager getDriverManager(String platform) throws Exception {
        if(platform.equals("android")) {
            return new AndroidDriverManager();
        } else if(platform.equals("ios")) {
            return new IOSDriverManager();
        } else {
            throw new Exception("Invalid platform !");
        }
    }
}
