
package primeiroProjeto;


public class Pessoa {
    String nome = "Arthur";
    int idade = 16;
    double peso = 69.99;
    char inicial = 'A';
    
    public void apresentar() {
        System.out.println("Nome: " + nome + "\nIdade: " + idade + "\nPeso: " + peso + "\nInicial: " + inicial);
    }
}
