package bank.management.system;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Properties;

public class conn {

    Connection c;
    Statement s;

    public conn() {
        try {
            Properties properties = loadProperties();
            String url = setting("DB_URL", properties.getProperty("db.url"),
                    "jdbc:mysql://localhost:3306/bankmanagementsystem");
            String user = setting("DB_USER", properties.getProperty("db.user"), "root");
            String password = setting("DB_PASSWORD", properties.getProperty("db.password"), "");
            c = DriverManager.getConnection(url, user, password);
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = new FileInputStream("config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            return properties;
        }
        return properties;
    }

    private String setting(String environmentVariable, String fileValue, String fallback) {
        String environmentValue = System.getenv(environmentVariable);
        if (environmentValue != null && !environmentValue.trim().isEmpty()) {
            return environmentValue;
        }
        if (fileValue != null && !fileValue.trim().isEmpty()) {
            return fileValue;
        }
        return fallback;
    }
}
