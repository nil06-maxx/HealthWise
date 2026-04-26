package util;

import java.sql.Connection;
import java.sql.Statement;

public class DBInitializer {

    public static void initialize() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT,
                    role TEXT,
                    username TEXT,
                    password TEXT,
                    age INTEGER,
                    disease TEXT,
                    specialization TEXT
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS appointments (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor_id INTEGER,
                    date TEXT,
                    status TEXT,
                    prescription TEXT
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS bills (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    amount REAL,
                    description TEXT
                )
            """);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}