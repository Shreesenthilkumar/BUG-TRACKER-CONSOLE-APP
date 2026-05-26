package util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBUtil {

    @Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${spring.datasource.username}")
    private String dbUsername;

    public String getDbUrl() { return dbUrl; }
    public String getDbUsername() { return dbUsername; }

    public void printConnectionInfo() {
        System.out.println("Connected to DB: " + dbUrl + " as user: " + dbUsername);
    }
}
