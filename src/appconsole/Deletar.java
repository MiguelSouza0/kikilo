package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto (Apagar.java): apagar um objeto que tenha relacionamento(s)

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
		// TODO: localizar um Cartao e apagar em cascata (Cartao + Itens),
		// evitando que os Itens fiquem orfaos no banco
	}

	// =================================================
	public static void main(String[] args) {
		new Deletar();
	}
}
