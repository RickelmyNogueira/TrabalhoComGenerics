import static java.lang.Double.compare;

public class Produto implements Comparable<Produto>{
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }


    @Override
    public String toString(){
        return nome + " R$ " + preco;
    }

    @Override
    public int compareTo(Produto produto){
        return compare(this.preco, produto.preco);
    }
}
