package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: listar todos os objetos do banco, incluindo seus relacionamentos

import java.util.List;

import com.db4o.ObjectContainer;
import com.db4o.query.Query;

import model.Produto;
import util.Util;

public class Listar {
	private ObjectContainer manager;

	public Listar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			listarProdutos();
			listarCartoes();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		Util.desconectar();
		System.out.println("\nfim do programa !");
	}

	private void listarProdutos() {
		System.out.println("\n---listagem de produtos:");
		Query q = manager.query();
		q.constrain(Produto.class);
		List<Produto> produtos = q.execute();
		for (Produto p : produtos)
			System.out.println("id=" + p.getId() + ", nome=" + p.getNome() + ", preco=" + p.getPreco()
					+ ", pesado=" + p.isPesado());
	}

	private void listarCartoes() {
		// TODO: consultar e listar todos os Cartao, incluindo os Itens de cada um (relacionamento)
	}

	// =================================================
	public static void main(String[] args) {
		new Listar();
	}
}
