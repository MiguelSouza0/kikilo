package servico;

/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/

import java.util.List;
import model.Produto;
import repositorio.Repositorio;
import repositorio.RepositorioItem;
import repositorio.RepositorioProduto;

public class ServicoProduto {
	protected static RepositorioProduto repProduto = new RepositorioProduto();
	protected static RepositorioItem repItem = new RepositorioItem();

	private ServicoProduto() {
	}

	public static Produto localizar(int id) {
		return repProduto.localizar(id);
	}

	public static Produto localizar(String nome) {
		return repProduto.localizarNome(nome);
	}

	public static Produto cadastrar(String nome, double preco, boolean pesado) throws Exception {
		try {
			Repositorio.begin();

			if (nome == null || nome.isBlank())
				throw new Exception("criar produto - nome vazio");
			nome = nome.trim();

			Produto p = repProduto.localizarNome(nome);
			if (p != null)
				throw new Exception("criar produto - nome ja existe:" + nome);

			if (preco <= 0)
				throw new Exception("criar produto - preco deve ser maior que zero:" + preco);

			p = new Produto(nome, preco, pesado);

			repProduto.persistir(p);
			Repositorio.commit();
			return p;

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	// a mudanca de preco nao altera o valor dos itens ja lancados
	public static void alterar(int id, String nome, double preco, boolean pesado) throws Exception {
		try {
			Repositorio.begin();

			Produto p = repProduto.localizar(id);
			if (p == null)
				throw new Exception("alterar produto - produto inexistente:" + id);

			if (nome == null || nome.isBlank())
				throw new Exception("alterar produto - nome vazio");
			nome = nome.trim();

			Produto outro = repProduto.localizarNome(nome);
			if (outro != null && outro.getId() != p.getId())
				throw new Exception("alterar produto - nome ja existe:" + nome);

			if (preco <= 0)
				throw new Exception("alterar produto - preco deve ser maior que zero:" + preco);

			// a quantidade dos itens (unidades ou quilos) depende deste campo
			if (p.isPesado() != pesado && repItem.contarPorProduto(p.getId()) > 0)
				throw new Exception("alterar produto - ha itens com este produto, 'pesado' nao pode mudar");

			p.setNome(nome);
			p.setPreco(preco);
			p.setPesado(pesado);

			repProduto.atualizar(p);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static void apagar(int id) throws Exception {
		try {
			Repositorio.begin();

			Produto p = repProduto.localizar(id);
			if (p == null)
				throw new Exception("apagar produto - produto inexistente:" + id);

			if (repItem.contarPorProduto(p.getId()) > 0)
				throw new Exception("apagar produto - ha itens com este produto:" + id);

			repProduto.deletar(p);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static List<Produto> listar() {
		return repProduto.listar();
	}
}
