/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/
package repositorio;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.TypedQuery;
import model.Cartao;

public class RepositorioCartao extends Repositorio<Cartao> {

	// consulta do tema: quais os cartoes na data X
	public List<Cartao> listarPorData(LocalDate data) {
		TypedQuery<Cartao> q = manager.createQuery("""
				select c from Cartao c where c.data = :data order by c.id
				""", Cartao.class);
		q.setParameter("data", data);

		return q.getResultList();
	}

	// consulta do tema: quais os cartoes com mais de X itens
	public List<Cartao> listarComMaisDeItens(int x) {
		TypedQuery<Cartao> q = manager.createQuery("""
				select c from Cartao c where size(c.listaDeItens) > :x order by c.id
				""", Cartao.class);
		q.setParameter("x", x);

		return q.getResultList();
	}
}
