/**
 * 
 */
package br.com.rpires.dao.factory;

import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.rpires.domain.Estoque;
import br.com.rpires.domain.Produto;

/**
 * @author rodrigo.pires
 *
 */
public class ProdutoFactory {

	
	public static Produto convert(ResultSet rs) throws SQLException {
		Produto prod = new Produto();
		prod.setId(rs.getLong("ID_PRODUTO"));
		prod.setCodigo(rs.getString("CODIGO"));
		prod.setNome(rs.getString("NOME"));
		prod.setDescricao(rs.getString("DESCRICAO"));
		prod.setValor(rs.getBigDecimal("VALOR"));
		prod.setCor(rs.getString("COR"));
		Long idEstoque = rs.getLong("ID_ESTOQUE_FK");
		if (!rs.wasNull()) {
			prod.setIdEstoqueFk(idEstoque);
		}
		try {
			Long estoqueId = rs.getLong("ID_ESTOQUE");
			if (!rs.wasNull()) {
				Estoque estoque = new Estoque();
				estoque.setId(estoqueId);
				estoque.setCodigo(rs.getString("ESTOQUE_CODIGO"));
				estoque.setNome(rs.getString("ESTOQUE_NOME"));
				estoque.setQuantidadeDisponivel(rs.getInt("QUANTIDADE_DISPONIVEL"));
				prod.setEstoque(estoque);
			}
		} catch (SQLException e) {
			// Query sem join de estoque.
		}
		return prod;
	}
}
