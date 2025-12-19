
package Arrays;

import java.util.Arrays;

public class App {
   
    public static void main(String[] args) {
       // Arrays em java tem tamanho fixo
        // Ou seja, criando um array com 5 itens
        // ele smepre terá 5 itens, não posso
        // acrescentar mais ou retirar
        int[] numeros;
        // Existem DUAS formas de declarar arrays
        // 1 - Usando o operador new
        numeros = new int [5]; // o array 'numeros' tem 5 itens
        numeros[0] = 45;
        numeros[1] = 50;
        numeros[2] = 87;
        numeros[3] = 99;
        numeros[4] = 390;
        System.out.println("Arrays não ordenados");
                
        
        for (int i=0;i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
        
        
        // 2 = Passando os valores diretamente
        String[] nomes = {"Leonardo", "Arthur", "Athos"};
        for (int i=0;i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
        
       // Ordena os elementos do meu array  
       // Se forem numeros, ordena do menor para o maior
       // Se forem strings, ordena por ordem alfabetica
       Arrays.sort(nomes);
       System.out.println("Arrays ordenados");
        for (int i=0;i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
        
        // Transforma o array em uma string com todos os valores
        String texto = Arrays.toString(numeros);
        System.out.println(texto);
        
        
        // Procura dentro de um array ordenado, qual o índice do valor que eu passei
        int index = Arrays.binarySearch(numeros, 87);
        System.out.println(index);
        
        
        // Array equals(array1, array2) compara se dois arrays são iguais
        // retorna true ou false
        int [] a = {1,2,3};
        int [] b = {1,2,3};
        System.out.println(Arrays.equals(a, b));
        
        
        // Arrays.fill(array, valor) preenche o array com o valor indicado
        // ou seja, o valor de TODOS os itens se torna o mesmod
        int[] notas = {70,80,90};
        Arrays.fill(notas, 100);
        System.out.println(Arrays.toString(notas));
        
        
        //Arryas.copyOf(array, tamanho) cria uma cópia do array original
        // com o tamanho (length) especificado
        int [] copiaNotas = Arrays.copyOf(notas, 2);
        int [] outraCopiaNotas = Arrays.copyOf(notas, 5);
        System.out.println("Array menor: " + Arrays.toString(copiaNotas));
        System.out.println("Array maior: " + Arrays.toString(outraCopiaNotas));
        
        
        //Arrays.copyOfRange(arrayOriginal, indiceInicial, indiceFinal)
        // cria uma cópia do array original começando pelo índice inicial e terminando
        // pelo índice final que passamos
        String[] paises = {"Brasil", "Russia", "India", "China", "Africa do Sul"};
        String[] paisesAsiaticos = Arrays.copyOfRange(paises, 2, 4);
        System.out.println("Array menor: " + Arrays.toString(paises));
        System.out.println("Array asiaticos: " + Arrays.toString(paisesAsiaticos));
        
        
        //Arrays.stream(array) transforma meu array em uma Stream
        // o que basicamente me permite acessar outros métodos
        int [] meusNumeros = {1,2,3,4,5};
        //.sum() é um deles. Ele soma todos os itens do array
        System.out.println(Arrays.stream(meusNumeros).sum());
        // .everage() calcula a média dos valores do array
        System.out.println(Arrays.stream(meusNumeros).average());
        
        
        // .filter(condicao) filtra o array/stream de acordo com a condição
        // que passamos. A condição deve ser uma arrow function
        // .forEach(condicao) é um for que aplica uma arrow function para cada
        // item do array
        Arrays.stream(numeros)
                .filter(num -> num % 2 == 0)
                .forEach(num -> System.out.println(num));
    }  
}
