
package arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Mercado {
    public static void main(String[] args) {
    Pao pao = new Pao("Pão");
        Iphone11 Iphone11 = new Iphone11("Iphone 11");
        Laranja Laranja = new Laranja("Larnja");
        ArrayList<Produtos> carrinho = new ArrayList<>();
        
        Scanner sc = new Scanner(System.in);
        
        int opcao = 0;

           do{
               
               System.out.println("=== Bem vindo(a) ao nosso mercado! ==="
                + "\n 1- Comprar"
                + "\n 2- Remover"
                + "\n 3- Mostrar Carrinho"
                + "\n 4- Pagar"
                + "\n 5- Sair");
                System.out.println("Escolha uma opção: ");
               opcao = sc.nextInt();
               switch(opcao){
            case 1:
                System.out.println(
                "\n 1- Pão"
                +"\n 2- Iphone 11"
                +"\n 3- Laranja"
                );
                     
               System.out.println("Escolha um produto para adicionar ao carrinho: ");
               int opcao2 = 0;
               
               opcao2 = sc.nextInt();
               if(opcao2 == 1){
                   carrinho.add(pao);
               }else if(opcao2 == 2){
                    carrinho.add(Iphone11);
               }else if(opcao2 == 3){
                    carrinho.add(Laranja);              
               }else{
                   System.out.println("Opção invalida! ");
               }
               break;
            case 2:
                System.out.println(
                "\n 1- Pão"
                +"\n 2- Iphone 11"
                +"\n 3- Laranja"
                );
                System.out.println("Escolha um produto para remover: ");
                int opcao3 = 0;
                
                opcao3 = sc.nextInt();
                if(opcao3 == 1){
                    carrinho.remove(pao);
                }else if(opcao3 == 2){
                    carrinho.remove(Iphone11);
                }else if(opcao3 == 3){
                    carrinho.remove(Laranja);
                }else{
                    System.out.println("Opção invalida! ");
                }
                    
                break;
            case 3:
                System.out.println("Seu carrinho: " + carrinho);
                break;
            case 4:
                boolean carrinhoCheio = carrinho.isEmpty();
                if(carrinhoCheio == true){
                    System.out.println("Não tem nenhum produto no seu carrinho para efetuar o pagamento");
                }else if(carrinhoCheio == false){
                    System.out.println("Pagamento efetuado com sucesso! ");
                    carrinho.clear();
                }
                   
                break;
            case 5:
                System.out.println("Saindo, até mais...");
                break;
            default:
                System.out.println("Opção invalida! ");
               }
           }while(opcao != 5);
    }
}
