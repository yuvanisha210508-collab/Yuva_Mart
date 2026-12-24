
package com.yuvamart.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DatabaseConfig {

    public static HikariDataSource createDataSource() {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(
            System.getenv().getOrDefault(
                "DB_URL",
                "jdbc:mysql://localhost:3306/yuvamart"
            )
        );

        config.setUsername(
            System.getenv().getOrDefault("DB_USERNAME", "root")
        );

        String password = System.getenv("DB_PASSWORD");

        if (password == null) {
            throw new IllegalStateException(
                "Please configure the DB_PASSWORD environment variable."
            );
        }

        config.setPassword(password);
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setPoolName("YuvaMartPool");

        return new HikariDataSource(config);
    }
}
