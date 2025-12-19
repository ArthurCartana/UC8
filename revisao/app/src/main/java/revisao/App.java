
package revisao;

import java.util.Arrays; // Importando a classe Arrays do pacote java.util

public class App {
   

    public static void main(String[] args) {
        
        Pessoa pessoa = new Pessoa("Arthur", 16, 70.00);
        pessoa.andar();
        Pessoa.falar();
        
        System.out.println("Progama executando...");
        
}
}