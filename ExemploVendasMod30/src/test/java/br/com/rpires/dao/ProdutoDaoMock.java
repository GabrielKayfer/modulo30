package br.com.rpires.dao;

import java.util.Collection;

import br.com.rpires.domain.Estoque;
import br.com.rpires.domain.Produto;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;

public class ProdutoDaoMock implements IProdutoDAO {

	@Override
	public Boolean cadastrar(Produto entity) throws TipoChaveNaoEncontradaException {
		return true;
	}

	@Override
	public void excluir(String valor) {
	}

	@Override
	public void alterar(Produto entity) throws TipoChaveNaoEncontradaException {
	}

	@Override
	public Produto consultar(String valor) {
		Produto produto = new Produto();
		produto.setCodigo(valor);
		produto.setCor("Azul");
		Estoque estoque = new Estoque();
		estoque.setId(1L);
		estoque.setCodigo("EST-" + valor);
		estoque.setNome("Estoque mock");
		estoque.setQuantidadeDisponivel(20);
		produto.setEstoque(estoque);
		return produto;
	}

	@Override
	public Collection<Produto> buscarTodos() {
		return null;
	}
}
