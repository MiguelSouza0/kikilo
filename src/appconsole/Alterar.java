package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: remover um relacionamento existente entre dois objetos do banco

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
		// TODO: localizar um Cartao e remover um dos seus Itens (relacionamento
		// Cartao-Item), atualizar o Cartao no banco e cuidar do Item que fica orfao
	}

	// =================================================
	public static void main(String[] args) {
		new Alterar();
	}
}
