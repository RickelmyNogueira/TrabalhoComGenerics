import java.util.Collections;
import java.util.List;

public class ListaUtil  {
    public static void ordenarExibir (List<Produto> produto){
        Collections.sort(produto);
        for (Object dado : produto){
            System.out.println(dado);
        }
    }
}
