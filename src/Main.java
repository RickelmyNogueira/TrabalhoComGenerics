import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produto =  new ArrayList<>();
        produto.add(new Produto("TV", 750));
        produto.add(new Produto("Celular", 550));
        produto.add(new Produto("Tablet", 250));
        produto.add(new Produto("Video-game", 1000));

        ListaUtil.ordenarExibir(produto);






    }
}
