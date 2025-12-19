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
public class CriarTabela {
    public static void criarTabelaUsuarios(Connection conexao) {
    String sql = "CREATE TABLE IF NOT EXISTS clientes ("
               + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
               + "nome TEXT NOT NULL, "
               + "email TEXT NOT NULL UNIQUE)";
    
    // Statement é o comando/instrução/consulta que queremos fazer
    // é uma INTERFACE que contém métodos que nos permitem EXECUTAR comando SQL/SQLite
    try(Statement smtm = conexao.createStatement()){
    smtm.execute(sql); // executa uma consulta simples
        System.out.println("Tabela 'clientes' criada ou já existente.");
    }catch (Exception e) {
        System.out.println("Erro ao criar tabeka: " + e.getMessage());}
    }
}
