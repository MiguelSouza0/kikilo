/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/
package repositorio;

import java.util.List;

import jakarta.persistence.TypedQuery;
import model.Item;

public class RepositorioItem extends Repositorio<Item> {

	public long contarPorProduto(long idProduto) {
		TypedQuery<Long> q = manager.createQuery("""
				select count(i) from Item i where i.produto.id = :id
				""", Long.class);
		q.setParameter("id", idProduto);

		return q.getSingleResult();
	}

	// consulta do tema: quais os itens do cartao X
	// join fetch: como o mapeamento e LAZY, ja traz o produto de cada item
	public List<Item> listarPorCartao(long idCartao) {
		TypedQuery<Item> q = manager.createQuery("""
				select i from Item i join fetch i.produto
				where i.cartao.id = :id order by i.id
				""", Item.class);
		q.setParameter("id", idCartao);

		return q.getResultList();
	}
}
