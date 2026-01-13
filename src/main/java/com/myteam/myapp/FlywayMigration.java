package com.myteam.myapp;

import org.flywaydb.core.Flyway;

public class FlywayMigration {
    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:mysql://localhost:3307/mysql?serverTimezone=UTC",
                            "myjavaproject", "password")
                .locations("classpath:db/migration")
                .baselineVersion("1")
                .baselineDescription("baseline from existing schema")
                .load();

        flyway.baseline();
        System.out.println("Migration completed!");
    }
}
