/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conectandoComBanco;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class ListarUsuarios {

    public static ArrayList ListarClientes(Connection conexao) {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Statement stmt = conexao.createStatement(); // Usamos executeQuery para executar um 'SELECT'
                // o resultado desde SELECT deve ser armazenado dentro de um ResultSet
                 ResultSet rs = stmt.executeQuery(sql)) {

            
            // O ResultSet possui o método nest(), que retorna true
            // caso haja uma PRÓXIMA LINHA na consulta
            // ou seja, enquanto houver uma próxima linha, ele lê ela
            while (rs.next()) {
                // getInt e getString servem para retornar os valores em cada
                // coluna dos resultados da minha consulta
                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email")
                );
                lista.add(cliente);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
        }
        return lista;
    }
}
