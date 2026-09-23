package org.sebsy.compta.infra;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class Db {

    private static final HikariDataSource DATA_SOURCE;
    static {
        HikariConfig cfg = new HikariConfig();
        cfg.setJdbcUrl(Env.Required("DB_URL"));
        cfg.setUsername(Env.Required("DB_USER"));
        cfg.setPassword(Env.Required("DB_PASSWORD"));

        cfg.setMaximumPoolSize(5);
        cfg.setConnectionTimeout(3000);
        cfg.setLeakDetectionThreshold(20000);

        DATA_SOURCE = new HikariDataSource(cfg);
    }

    public static DataSource DataSource(){
        return DATA_SOURCE;
    }

}
