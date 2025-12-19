/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package revisao;

/**
 *
 * @author ARTHURCARTANAMELLODO
 */
public class Pessoa {
    private String nome; // atributo do tipo String
    private int idade; // atributo do tipo int (números inteiros)
    private double peso; // atributo do tipo double (números com casa decimal)

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public Pessoa(String nome, int idade, double peso) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
    }
    
    public void andar() {
        System.out.println(this.nome + "está andando");
    }
    public static void falar() {
        System.out.println("Blablabla");
    }
}
