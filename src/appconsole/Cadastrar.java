package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: cadastrar varios objetos no banco, incluindo seus relacionamentos

import com.db4o.ObjectContainer;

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
		// TODO: criar e persistir varios objetos Produto (leves e pesados)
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
