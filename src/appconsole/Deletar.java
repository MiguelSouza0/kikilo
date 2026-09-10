package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto (Apagar.java): apagar um objeto que tenha relacionamento(s)

import java.util.List;
import com.db4o.query.Query;
import model.Cartao;
import model.Item;

import com.db4o.ObjectContainer;
import util.Util;

public class Deletar {
	private ObjectContainer manager;

	public Deletar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			apagarCartao();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		Util.desconectar();
		System.out.println("\nfim do programa !");
	}

	private void apagarCartao() {
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		Cartao cartao = cartoes.get(0);

		for (Item item : cartao.getListaDeItens())
			manager.delete(item);

		manager.delete(cartao);
		manager.commit();

		System.out.println("cartao id=" + cartao.getId() + " apagado, junto com seus itens");
	}

	// =================================================
	public static void main(String[] args) {
		new Deletar();
	}
}
