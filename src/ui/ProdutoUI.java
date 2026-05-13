package ui;

import service.ProdutoService;

public class ProdutoUI {

    private ProdutoService service;

    public ProdutoUI() {
        service = new ProdutoService();
    }

    public void iniciar() {

        service.cadastrarProduto("Notebook", 3500);
        service.cadastrarProduto("Mouse", 120);

        service.listarProdutos();
    }
}