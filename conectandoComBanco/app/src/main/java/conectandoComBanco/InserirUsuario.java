/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conectandoComBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class InserirUsuario {

    public static void inserirUsuario(Connection conexao, String nome, String email) {
        // Consulta para inserir dados dos clientes
        String sql = "INSERT INTO clientes (nome, email) VALUES (?, ?)";
        // try = tente
        // PreparedStatement precisa ser PREPARADO antes de ser EXECUTADO
        // Usamos '?' para representar valores que serão trocados
        // Depois de usar setString(), podemos então executar o comando
        // através de executeUpdate()
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, nome); // Substitui o primeiro ? por 'nome'
            pstmt.setString(2, email); // Substitui o segundo ? por 'email'
            pstmt.executeUpdate();
            System.out.println("Cliente inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }
}
