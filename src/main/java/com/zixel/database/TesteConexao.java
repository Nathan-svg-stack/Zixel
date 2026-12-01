package com.zixel.database;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {
    public static void main(String[] args) {
        try (Connection conectar = ZixelConnectionDatabase.conectarBancoDeDados()) {
            System.out.println("conexao conectada com exito");
        } catch (SQLException e) {
            System.out.println("deu ruim");
        e.printStackTrace();
        }
    }
}