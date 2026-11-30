/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/
package repositorio;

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
}
