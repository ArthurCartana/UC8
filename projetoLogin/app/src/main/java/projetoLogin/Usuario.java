/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetoLogin;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class Usuario {
    private String name;
    private String email;
    private char[] senha;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public char[] getSenha() {
        return senha;
    }

    public void setSenha(char[] senha) {
        this.senha = senha;
    }

    public Usuario(String name, String email, char[] senha) {
        this.name = name;
        this.email = email;
        this.senha = senha;
    }
    
}
