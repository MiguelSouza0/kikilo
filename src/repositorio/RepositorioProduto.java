/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/
package repositorio;

import jakarta.persistence.TypedQuery;
import model.Produto;

public class RepositorioProduto extends Repositorio<Produto> {

	// ignora maiusculas/minusculas
	public Produto localizarNome(String nome) {
		TypedQuery<Produto> q = manager.createQuery("""
				select p from Produto p where lower(p.nome) = lower(:nome) order by p.id
				""", Produto.class);
		q.setParameter("nome", nome);
		q.setMaxResults(1);

		return q.getSingleResultOrNull();
	}
}
