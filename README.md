# Ordenação de Produtos com Comparable
 
Exercício de Java que mostra como ordenar objetos de uma lista usando a interface `Comparable`. Os produtos são organizados do mais barato para o mais caro e exibidos no console.
 
## Como funciona
 
1. A classe `Produto` implementa `Comparable<Produto>` e define a regra de ordenação no método `compareTo`, que compara os preços com `Double.compare`.
2. A classe `ListaUtil` tem o método estático `ordenarExibir`, que ordena a lista com `Collections.sort` e imprime cada elemento.
3. Na `Main`, quatro produtos são adicionados a uma lista fora de ordem e depois enviados para `ListaUtil`.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Main.java` | Classe principal: cria a lista de produtos e chama a ordenação |
| `Produto.java` | Entidade `Produto` com nome e preço, que implementa `Comparable` |
| `ListaUtil.java` | Classe utilitária que ordena e exibe a lista |

## Conceitos praticados
 
- Interface `Comparable<T>` e o método `compareTo`
- Ordenação de listas com `Collections.sort`
- Método estático em classe utilitária
- Sobrescrita de `toString`
- Lista genérica com `ArrayList<Produto>`
- Importação estática (`import static`)
