package br.com.rpires;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;
import java.util.Collection;

import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import br.com.rpires.dao.EstoqueDAO;
import br.com.rpires.dao.IEstoqueDAO;
import br.com.rpires.dao.IProdutoDAO;
import br.com.rpires.dao.ProdutoDAO;
import br.com.rpires.domain.Estoque;
import br.com.rpires.domain.Produto;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.MaisDeUmRegistroException;
import br.com.rpires.exceptions.TableException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;

public class ProdutoDAOTest {

	private IProdutoDAO produtoDao;
	private IEstoqueDAO estoqueDao;

	public ProdutoDAOTest() {
		produtoDao = new ProdutoDAO();
		estoqueDao = new EstoqueDAO();
	}

	@After
	public void end() throws DAOException {
		Collection<Produto> list = produtoDao.buscarTodos();
		list.forEach(prod -> {
			try {
				produtoDao.excluir(prod.getCodigo());
			} catch (DAOException e) {
				e.printStackTrace();
			}
		});

		Collection<Estoque> estoques = estoqueDao.buscarTodos();
		estoques.forEach(est -> {
			try {
				estoqueDao.excluir(est.getCodigo());
			} catch (DAOException e) {
				e.printStackTrace();
			}
		});
	}

	private Produto criarProduto(String codigo) throws TipoChaveNaoEncontradaException, DAOException {
		Estoque estoque = criarEstoque(codigo);
		Produto produto = new Produto();
		produto.setCodigo(codigo);
		produto.setCor("Azul");
		produto.setDescricao("Produto 1");
		produto.setEstoque(estoque);
		produto.setNome("Produto 1");
		produto.setValor(BigDecimal.TEN);
		produtoDao.cadastrar(produto);
		return produto;
	}

	private Estoque criarEstoque(String codigo) throws TipoChaveNaoEncontradaException, DAOException {
		Estoque estoque = new Estoque();
		estoque.setCodigo("EST-" + codigo);
		estoque.setNome("Estoque " + codigo);
		estoque.setQuantidadeDisponivel(100);
		estoqueDao.cadastrar(estoque);
		return estoque;
	}

	private void excluir(String valor) throws DAOException {
		this.produtoDao.excluir(valor);
	}

	@Test
	public void pesquisar() throws MaisDeUmRegistroException, TableException, DAOException, TipoChaveNaoEncontradaException {
		Produto produto = criarProduto("A1");
		Assert.assertNotNull(produto);
		Produto produtoDB = this.produtoDao.consultar(produto.getCodigo());
		Assert.assertNotNull(produtoDB);
		Assert.assertEquals("Azul", produtoDB.getCor());
		Assert.assertNotNull(produtoDB.getIdEstoqueFk());
		excluir(produtoDB.getCodigo());
	}

	@Test
	public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
		Produto produto = criarProduto("A2");
		Assert.assertNotNull(produto);
		Assert.assertEquals("Azul", produto.getCor());
		Assert.assertNotNull(produto.getIdEstoqueFk());
		excluir(produto.getCodigo());
	}

	@Test
	public void excluir() throws DAOException, TipoChaveNaoEncontradaException, MaisDeUmRegistroException, TableException {
		Produto produto = criarProduto("A3");
		Assert.assertNotNull(produto);
		excluir(produto.getCodigo());
		Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
		assertNull(produtoBD);
	}

	@Test
	public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException, MaisDeUmRegistroException, TableException {
		Produto produto = criarProduto("A4");
		produto.setNome("Rodrigo Pires");
		produto.setCor("Vermelho");
		produtoDao.alterar(produto);
		Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
		assertNotNull(produtoBD);
		Assert.assertEquals("Rodrigo Pires", produtoBD.getNome());
		Assert.assertEquals("Vermelho", produtoBD.getCor());

		excluir(produto.getCodigo());
		Produto produtoBD1 = this.produtoDao.consultar(produto.getCodigo());
		assertNull(produtoBD1);
	}

	@Test
	public void buscarTodos() throws DAOException, TipoChaveNaoEncontradaException {
		criarProduto("A5");
		criarProduto("A6");
		Collection<Produto> list = produtoDao.buscarTodos();
		assertTrue(list != null);
		assertTrue(list.size() == 2);

		for (Produto prod : list) {
			excluir(prod.getCodigo());
		}

		list = produtoDao.buscarTodos();
		assertTrue(list != null);
		assertTrue(list.size() == 0);
	}
}
