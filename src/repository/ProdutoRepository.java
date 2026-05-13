package repository;

import java.util.ArrayList;
import model.Produto;

public class ProdutoRepository {

    private ArrayList<Produto> produtos = new ArrayList<>();

    public void salvar(Produto produto) {
        produtos.add(produto);
    }

    public ArrayList<Produto> listar() {
        return produtos;
    }
}