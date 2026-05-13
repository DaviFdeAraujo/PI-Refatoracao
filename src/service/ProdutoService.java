package service;

import model.Produto;
import repository.ProdutoRepository;

public class ProdutoService {

    private ProdutoRepository repository;

    public ProdutoService() {
        repository = new ProdutoRepository();
    }

    public void cadastrarProduto(String nome, double preco) {

        if(nome == null || nome.isEmpty()) {
            System.out.println("Nome inválido");
            return;
        }

        if(preco <= 0) {
            System.out.println("Preço inválido");
            return;
        }

        Produto produto = new Produto(nome, preco);

        repository.salvar(produto);

        System.out.println("Produto cadastrado com sucesso!");
    }

    public void listarProdutos() {

        for(Produto p : repository.listar()) {

            System.out.println("----------------");
            System.out.println("Nome: " + p.getNome());
            System.out.println("Preço: " + p.getPreco());
        }
    }
}