package ui.console;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: remover um relacionamento existente entre dois objetos do banco

import jakarta.persistence.EntityManager;
import model.Cartao;
import model.Item;
import repositorio.Util;

public class Alterar {
	private EntityManager manager;

	public Alterar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			removerItemDoCartao();

		} catch (Exception e) {
			if (manager != null && manager.getTransaction().isActive())
				manager.getTransaction().rollback();
			System.out.println("problema: " + e.getMessage());
		}

		try {
			Util.desconectar();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("\nfim do programa !");
	}

	private void removerItemDoCartao() {
		Cartao cartao = manager
				.createQuery("select c from Cartao c where size(c.listaDeItens) > 0 order by c.id", Cartao.class)
				.setMaxResults(1)
				.getSingleResultOrNull();
		if (cartao == null) {
			System.out.println("nenhum cartao com itens no banco");
			return;
		}

		manager.getTransaction().begin();
		Item item = cartao.getListaDeItens().get(0);
		// orphanRemoval: o item removido da lista e apagado do banco
		cartao.removerItem(item);
		manager.getTransaction().commit();

		System.out.println("item id=" + item.getId() + " removido do cartao id=" + cartao.getId());
	}

	// =================================================
	public static void main(String[] args) {
		new Alterar();
	}
}
