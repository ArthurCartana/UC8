package arrayList;
import java.util.Scanner;


public class UsandoScanner {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner sc = new Scanner(System.in);
        
        int numero1, numero2;
        System.out.println("Digite um número: ");
        // Armazenar um número inteiro passado pelo usuário
        numero1 = sc.nextInt();
        System.out.println(numero1);
        
        System.out.println("Digite outro número: ");
        numero2 = sc.nextInt();
        
        System.out.println("Soma: " + (numero1 + numero2));
        sc.nextLine();
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine(); // para Strings
        
        System.out.println("Digite sua altura: ");
        double altura = sc.nextDouble(); // para Doubles
        
        System.out.println("Olá" + nome + ", você tem " + altura + " de altura");
    }
}
