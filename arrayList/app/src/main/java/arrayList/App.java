
package arrayList;

import java.util.ArrayList;

public class App {
   

    public static void main(String[] args) {
       // Estamos declarnado um ArrayList que aceita Strings
       ArrayList<String> nomes = new ArrayList<String>();
       //Para adicionar, usamos .add(valor)
       nomes.add("Leo");
       nomes.add("Cartana");
       nomes.add("Pedro");
       System.out.println(nomes);
       
       // Para remover, usamos .remove(indice)
       nomes.remove(0);
       System.out.println(nomes);
        
       // O método .add permite adicionar o item no índice especificado
       nomes.add(1,"Athos");
        System.out.println(nomes);
        
       // O método .remove permite remover por valor também
       // Ele remove o primeiro item que tiver aquele valor
       nomes.remove("Athos");
        System.out.println(nomes);
       
       // O método .get(ìndice) me permite acessar um valor dentro do ArrayList 
       String elemento = nomes.get(0);
        System.out.println(elemento);
        
       // O método .indexOf(valor) retorna o índice do item que eu solicitei
       // retorna -1 caso o ArrayList não tenha este item
       int indiceNome = nomes.indexOf("Cartana");
        System.out.println(indiceNome);
        
        // O método. lastIndexOF(valor) retorna o índice do último item com o valor que eu solicitei
        // Retorna -1 caso o ArrayList não tenha este item
        int ultimoIndiceNome = nomes.lastIndexOf("Pedro");
        System.out.println(ultimoIndiceNome);
        
        // O método .set(índice, valor) permite trocar o valor de um item passado
        // O índice do itemque queremos trocar e o novo valor
        nomes.set(1, "Athos");
        System.out.println(nomes);
        
        //O método size() retorna a quantidade de itens do ArrayList
        int tamanho = nomes.size();
        System.out.println(tamanho);
        
        
        // O método isEmpty() retorna 'true' se o ArrayList estiver vazio
        // e retorna 'false' se ele tiver algum item
        System.out.println(nomes.isEmpty());
        
        // O método .contains(valor) verifica se o ArrayList tem um determinado item ou não
        System.out.println(nomes.contains("Cartana"));
        
        // O método .clear() remove todos os itens do ArrayList
        // não retorna nada
        nomes.clear();
        System.out.println(nomes);
        
        
       ArrayList<Integer> numeros = new ArrayList<>();
       
       numeros.add(1);
       numeros.add(2);
       numeros.add(3);
       System.out.println(numeros);
       //----------------------------------------
       numeros.remove(2);
       System.out.println(numeros);
       //----------------------------------------
       numeros.add(2,3);
       System.out.println(numeros);
       //----------------------------------------
       int numero = numeros.get(0);
       System.out.println(numero);
       //----------------------------------------
       numeros.set(2, 4);
       System.out.println(numeros);
       //----------------------------------------
       int indiceNumero = numeros.indexOf(2);
       System.out.println(indiceNumero);
       //----------------------------------------
       numeros.clear();
       System.out.println(numeros);
       //----------------------------------------
       System.out.println(numeros.isEmpty());
    }
}
