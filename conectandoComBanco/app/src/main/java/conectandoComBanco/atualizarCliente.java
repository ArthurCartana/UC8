/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conectandoComBanco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class atualizarCliente {

    public static void atualizarCliente(Connection conexao, String email, String novoNome, String novoEmail) {
        String sql = "UPDATE clientes SET nome = ?, email = ?  WHERE email = ?";

        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, novoNome);
            pstmt.setString(2, novoEmail);
            pstmt.setString(3, email);
            int linhasAtualizadas = pstmt.executeUpdate();
            
            if (linhasAtualizadas == 0) {
                System.out.println("Cliente não encontrado!");
            }else {
                System.out.println("Cliente atualizado com sucesso!");
            }
            System.out.println("Dados atualizados com sucesso!");
        } catch (SQLException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }
    }
}
