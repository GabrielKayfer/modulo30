package br.com.rpires.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.rpires.dao.generic.GenericDAO;
import br.com.rpires.domain.Estoque;

public class EstoqueDAO extends GenericDAO<Estoque, String> implements IEstoqueDAO {

	@Override
	public Class<Estoque> getTipoClasse() {
		return Estoque.class;
	}

	@Override
	public void atualiarDados(Estoque entity, Estoque entityCadastrado) {
		entityCadastrado.setCodigo(entity.getCodigo());
		entityCadastrado.setNome(entity.getNome());
		entityCadastrado.setQuantidadeDisponivel(entity.getQuantidadeDisponivel());
	}

	@Override
	protected String getQueryInsercao() {
		StringBuilder sb = new StringBuilder();
		sb.append("INSERT INTO TB_ESTOQUE ");
		sb.append("(ID, CODIGO, NOME, QUANTIDADE_DISPONIVEL)");
		sb.append("VALUES (nextval('sq_estoque'),?,?,?)");
		return sb.toString();
	}

	@Override
	protected String getQueryExclusao() {
		return "DELETE FROM TB_ESTOQUE WHERE CODIGO = ?";
	}

	@Override
	protected String getQueryAtualizacao() {
		StringBuilder sb = new StringBuilder();
		sb.append("UPDATE TB_ESTOQUE ");
		sb.append("SET NOME = ?, ");
		sb.append("QUANTIDADE_DISPONIVEL = ? ");
		sb.append("WHERE CODIGO = ?");
		return sb.toString();
	}

	@Override
	protected void setParametrosQueryInsercao(PreparedStatement stmInsert, Estoque entity) throws SQLException {
		stmInsert.setString(1, entity.getCodigo());
		stmInsert.setString(2, entity.getNome());
		stmInsert.setInt(3, entity.getQuantidadeDisponivel());
	}

	@Override
	protected void setParametrosQueryExclusao(PreparedStatement stmDelete, String valor) throws SQLException {
		stmDelete.setString(1, valor);
	}

	@Override
	protected void setParametrosQueryAtualizacao(PreparedStatement stmUpdate, Estoque entity) throws SQLException {
		stmUpdate.setString(1, entity.getNome());
		stmUpdate.setInt(2, entity.getQuantidadeDisponivel());
		stmUpdate.setString(3, entity.getCodigo());
	}

	@Override
	protected void setParametrosQuerySelect(PreparedStatement stmSelect, String valor) throws SQLException {
		stmSelect.setString(1, valor);
	}
}
