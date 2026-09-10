package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: remover um relacionamento existente entre dois objetos do banco

import java.util.List;
import com.db4o.query.Query;
import model.Cartao;
import model.Item;

import com.db4o.ObjectContainer;
import util.Util;

public class Alterar {
	private ObjectContainer manager;

	public Alterar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			removerItemDoCartao();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		Util.desconectar();
		System.out.println("\nfim do programa !");
	}

	private void removerItemDoCartao() {
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		Cartao cartao = cartoes.get(0);

		Item item = cartao.getListaDeItens().remove(0);
		cartao.setValorCartao(cartao.getValorCartao() - item.getValorItem());

		manager.store(cartao);
		manager.delete(item);
		manager.commit();

		System.out.println("item id=" + item.getId() + " removido do cartao id=" + cartao.getId());
	}

	// =================================================
	public static void main(String[] args) {
		new Alterar();
	}
}
