package servico;

/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/

import java.util.List;
import model.Cartao;
import model.Item;
import model.Produto;
import repositorio.Repositorio;
import repositorio.RepositorioCartao;
import repositorio.RepositorioItem;
import repositorio.RepositorioProduto;

public class ServicoItem {
	protected static RepositorioItem repItem = new RepositorioItem();
	protected static RepositorioCartao repCartao = new RepositorioCartao();
	protected static RepositorioProduto repProduto = new RepositorioProduto();

	private ServicoItem() {
	}

	public static Item localizar(int id) {
		return repItem.localizar(id);
	}

	// um item sempre pertence a um cartao
	public static Item cadastrar(int idCartao, int idProduto, double quantidade) throws Exception {
		try {
			Repositorio.begin();

			Cartao c = repCartao.localizar(idCartao);
			if (c == null)
				throw new Exception("criar item - cartao inexistente:" + idCartao);

			Produto p = repProduto.localizar(idProduto);
			if (p == null)
				throw new Exception("criar item - produto inexistente:" + idProduto);

			if (quantidade <= 0)
				throw new Exception("criar item - quantidade deve ser maior que zero:" + quantidade);

			if (!p.isPesado() && quantidade != Math.floor(quantidade))
				throw new Exception("criar item - produto por unidade exige quantidade inteira:" + quantidade);

			if (p.isPesado() && quantidade > 5)
				throw new Exception("criar item - peso maximo por item e de 5 kg:" + quantidade);

			Item i = c.adicionarItem(p, quantidade);

			repItem.persistir(i);
			Repositorio.commit();
			return i;

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static void alterar(int id, int idProduto, double quantidade) throws Exception {
		try {
			Repositorio.begin();

			Item i = repItem.localizar(id);
			if (i == null)
				throw new Exception("alterar item - item inexistente:" + id);

			Produto p = repProduto.localizar(idProduto);
			if (p == null)
				throw new Exception("alterar item - produto inexistente:" + idProduto);

			if (quantidade <= 0)
				throw new Exception("alterar item - quantidade deve ser maior que zero:" + quantidade);

			if (!p.isPesado() && quantidade != Math.floor(quantidade))
				throw new Exception("alterar item - produto por unidade exige quantidade inteira:" + quantidade);

			if (p.isPesado() && quantidade > 5)
				throw new Exception("alterar item - peso maximo por item e de 5 kg:" + quantidade);

			i.getCartao().alterarItem(i, p, quantidade);

			repItem.atualizar(i);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static void apagar(int id) throws Exception {
		try {
			Repositorio.begin();

			Item i = repItem.localizar(id);
			if (i == null)
				throw new Exception("apagar item - item inexistente:" + id);

			Cartao c = i.getCartao();
			c.removerItem(i); // atualiza o total do cartao

			repItem.deletar(i);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static List<Item> listar() {
		return repItem.listar();
	}

	public static List<Item> listarPorCartao(int idCartao) throws Exception {
		if (repCartao.localizar(idCartao) == null)
			throw new Exception("consultar item - cartao inexistente:" + idCartao);

		return repItem.listarPorCartao(idCartao);
	}
}
