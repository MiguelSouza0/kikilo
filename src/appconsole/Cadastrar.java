package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: cadastrar varios objetos no banco, incluindo seus relacionamentos

import java.time.LocalDateTime;
import java.util.function.Function;
import com.db4o.query.Query;
import model.Cartao;

import com.db4o.ObjectContainer;
import model.Produto;
import util.Util;

public class Cadastrar {
	private ObjectContainer manager;

	public Cadastrar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			cadastrarProdutos();
			cadastrarCartoes();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		Util.desconectar();
		System.out.println("\nfim do programa !");
	}

	private void cadastrarProdutos() {
		System.out.println("cadastrando produtos...");

		Produto p1 = new Produto("Refrigerante", 5.00, false);
		manager.store(p1);
		manager.commit();

		Produto p2 = new Produto("Suco", 4.50, false);
		manager.store(p2);
		manager.commit();

		Produto p3 = new Produto("Self-service", 49.90, true);
		manager.store(p3);
		manager.commit();
	}

	private void cadastrarCartoes() {
		System.out.println("cadastrando cartoes...");

		Function<String, Produto> buscarProdutoPorNome = nome -> {
			Query q = manager.query();
			q.constrain(Produto.class);
			q.descend("nome").constrain(nome);
			return (Produto) q.execute().get(0);
		};

		Produto refrigerante = buscarProdutoPorNome.apply("Refrigerante");
		Produto suco = buscarProdutoPorNome.apply("Suco");
		Produto selfService = buscarProdutoPorNome.apply("Self-service");

		Cartao c1 = new Cartao(LocalDateTime.of(2026, 9, 9, 12, 30));
		c1.adicionarItem(refrigerante, 2);
		c1.adicionarItem(selfService, 0.450);
		manager.store(c1);
		manager.commit();

		Cartao c2 = new Cartao(LocalDateTime.of(2026, 9, 10, 19, 0));
		c2.adicionarItem(suco, 1);
		c2.adicionarItem(selfService, 0.300);
		manager.store(c2);
		manager.commit();
	}

	// =================================================
	public static void main(String[] args) {
		new Cadastrar();
	}
}
