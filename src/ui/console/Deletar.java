package ui.console;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto (Apagar.java): apagar um objeto que tenha relacionamento(s)

import jakarta.persistence.EntityManager;
import model.Cartao;
import repositorio.Util;

public class Deletar {
	private EntityManager manager;

	public Deletar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			apagarCartao();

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

	private void apagarCartao() {
		Cartao cartao = manager
				.createQuery("select c from Cartao c order by c.id", Cartao.class)
				.setMaxResults(1)
				.getSingleResultOrNull();
		if (cartao == null) {
			System.out.println("nenhum cartao no banco");
			return;
		}

		manager.getTransaction().begin();
		// cascata: os itens do cartao sao apagados junto (os produtos permanecem)
		manager.remove(cartao);
		manager.getTransaction().commit();

		System.out.println("cartao id=" + cartao.getId() + " apagado, junto com seus itens");
	}

	// =================================================
	public static void main(String[] args) {
		new Deletar();
	}
}
