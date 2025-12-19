/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Biblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class LivroOperacoes {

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

    public static void criarTabelaLivros(Connection conexao) {
        String sql = "CREATE TABLE IF NOT EXISTS livros ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "titulo TEXT NOT NULL UNIQUE, "
                + "autor TEXT NOT NULL,"
                + "preco INTEGER NOT NULL)";
        try (Statement smtm = conexao.createStatement()) {
            smtm.execute(sql);
            System.out.println("Tabela 'livros' criada ou já existente.");
        } catch (Exception e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public static void adicionarLivro(Connection conexao, String titulo, String autor, int preco) {
        String sql = "INSERT INTO livros (titulo, autor, preco) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, preco);
            pstmt.executeUpdate();
            System.out.println("Livro inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao inserir livro: " + e.getMessage());
        }
    }

    public static ArrayList ListarLivros(Connection conexao) {
        ArrayList<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livros";

        try (Statement stmt = conexao.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Livro livro = new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("preco")
                );
                lista.add(livro);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }
        return lista;
    }

    public static void deletarLivro(Connection conexao, String titulo) {
        String sql = "DELETE FROM livros WHERE titulo = ?";

        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.executeUpdate();
            System.out.println("Livro deletado com sucesso!");
        } catch (SQLException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }
    }

    public static void atualizarLivro(Connection conexao, String titulo, int novoPreco) {
        String sql = "UPDATE livros SET preco = ?  WHERE titulo = ?";

        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, novoPreco);
            pstmt.setString(2, titulo);
            int linhasAtualizadas = pstmt.executeUpdate();

            if (linhasAtualizadas == 0) {
                System.out.println("Livro não encontrado!");
            } else {
                System.out.println("Livro atualizado com sucesso!");
            }
            System.out.println("Preco atualizado com sucesso!");
        } catch (SQLException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }
    }

    public static ArrayList ListarPorTitulo(Connection conexao, String titulo) {
        ArrayList<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livros WHERE titulo = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, titulo);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Livro livro = new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("preco")
                );
                lista.add(livro);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar livro: " + e.getMessage());
        }
        return lista;
    }
}
