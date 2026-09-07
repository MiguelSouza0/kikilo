package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: cadastrar varios objetos no banco, incluindo seus relacionamentos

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
		// TODO: criar Cartao(s), adicionar Item(s) (relacionamento Item-Produto
		// e Cartao-Item) e persistir em cascata
	}

	// =================================================
	public static void main(String[] args) {
		new Cadastrar();
	}
}
