package com.zixel.database;
import com.zixel.core.ZixelConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ZixelConnectionDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/zixel";
    private static final String USUARIO = ZixelConfig.getDbUser();
    private static final String SENHA = ZixelConfig.getDbPassword();;
    public static Connection conectarBancoDeDados() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}