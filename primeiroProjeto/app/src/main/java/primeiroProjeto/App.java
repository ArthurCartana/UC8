
package primeiroProjeto;

public class App {
    

    public static void main(String[] args) {
        // atalho: 'sou' e aí pressione ctrl + espaço + enter
        System.out.println("Hello world!");  
        
        Pessoa pessoa = new Pessoa();
        pessoa.apresentar();
        
        int[] numeros = new int[5]; // Cria um array de inteiros com 5 elementos
        numeros[0] = 80;
        numeros[1] = 35;
        numeros[2] = 99;
        System.out.println(numeros[0] + "" + numeros[1] + "" + numeros[2]);
        
        int[] maisNumeros = {99, 80 ,150, 24};
    }
}
