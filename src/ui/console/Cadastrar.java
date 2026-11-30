package ui.console;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: cadastrar varios objetos no banco, incluindo seus relacionamentos

import java.time.LocalDate;
import java.util.function.Function;

import jakarta.persistence.EntityManager;
import model.Cartao;
import model.Produto;
import repositorio.Util;

public class Cadastrar {
	private EntityManager manager;

	public Cadastrar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			cadastrarProdutos();
			cadastrarCartoes();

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

	private void cadastrarProdutos() {
		System.out.println("cadastrando produtos...");

		manager.getTransaction().begin();
		manager.persist(new Produto("Refrigerante", 5.00, false));
		manager.persist(new Produto("Suco", 4.50, false));
		manager.persist(new Produto("Self-service", 49.90, true));
		manager.persist(new Produto("Agua Mineral", 3.00, false));
		manager.persist(new Produto("Cerveja", 8.00, false));
		manager.persist(new Produto("Salgado", 6.50, false));
		manager.persist(new Produto("Sobremesa", 7.00, false));
		manager.persist(new Produto("Prato Feito", 65.00, true));
		manager.getTransaction().commit();
	}

	private void cadastrarCartoes() {
		System.out.println("cadastrando cartoes...");

		Function<String, Produto> buscarProdutoPorNome = nome -> manager
				.createQuery("select p from Produto p where p.nome = :nome", Produto.class)
				.setParameter("nome", nome)
				.getSingleResult();

		Produto refrigerante = buscarProdutoPorNome.apply("Refrigerante");
		Produto suco = buscarProdutoPorNome.apply("Suco");
		Produto selfService = buscarProdutoPorNome.apply("Self-service");
		Produto agua = buscarProdutoPorNome.apply("Agua Mineral");
		Produto cerveja = buscarProdutoPorNome.apply("Cerveja");
		Produto salgado = buscarProdutoPorNome.apply("Salgado");
		Produto sobremesa = buscarProdutoPorNome.apply("Sobremesa");
		Produto pratoFeito = buscarProdutoPorNome.apply("Prato Feito");

		manager.getTransaction().begin();

		// os itens sao gravados em cascata junto com o cartao
		Cartao c1 = new Cartao(LocalDate.of(2026, 9, 9));
		c1.adicionarItem(refrigerante, 2);
		c1.adicionarItem(selfService, 0.450);
		manager.persist(c1);

		Cartao c2 = new Cartao(LocalDate.of(2026, 9, 10));
		c2.adicionarItem(suco, 1);
		c2.adicionarItem(selfService, 0.300);
		manager.persist(c2);

		Cartao c3 = new Cartao(LocalDate.of(2026, 9, 10));
		c3.adicionarItem(agua, 3);
		c3.adicionarItem(cerveja, 2);
		c3.adicionarItem(selfService, 0.550);
		manager.persist(c3);

		Cartao c4 = new Cartao(LocalDate.of(2026, 9, 10));
		c4.adicionarItem(refrigerante, 1);
		c4.adicionarItem(salgado, 4);
		manager.persist(c4);

		Cartao c5 = new Cartao(LocalDate.of(2026, 9, 11));
		c5.adicionarItem(suco, 2);
		c5.adicionarItem(sobremesa, 1);
		c5.adicionarItem(pratoFeito, 0.800);
		c5.adicionarItem(cerveja, 3);
		manager.persist(c5);

		manager.getTransaction().commit();
	}

	// =================================================
	public static void main(String[] args) {
		new Cadastrar();
	}
}
