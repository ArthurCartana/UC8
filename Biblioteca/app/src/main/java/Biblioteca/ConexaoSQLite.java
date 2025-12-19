/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class ConexaoSQLite {
        public static Connection conectar() {
        Connection conexao = null;
        String url = "jdbc:sqlite:livros.db"; 

        try {
            conexao = DriverManager.getConnection(url);
            System.out.println("Conexão com SQLite estabelecida!");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
        }

        return conexao;
    }

    
    public void desconectar(Connection conexao) {
        try {
            if (conexao != null) {
                conexao.close();
                System.out.println("Conexão fechada");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar a conexão: " + e.getMessage());
        }
    }
}
