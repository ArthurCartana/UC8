/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conectandoComBanco;

import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class DeletaTabela {
     public static void deletarCliente(Connection conexao) {
        String sql = "DROP TABLE clientes";

        try(Statement smtm = conexao.createStatement()){
    smtm.execute(sql); // executa uma consulta simples
        System.out.println("Tabela 'clientes' criada ou já existente.");
    }catch (Exception e) {
        System.out.println("Erro ao criar tabeka: " + e.getMessage());}
    }
}
