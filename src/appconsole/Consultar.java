package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: implementar as 3 consultas do tema

import com.db4o.ObjectContainer;

import util.Util;

public class Consultar {
	private ObjectContainer manager;

	public Consultar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			consultarCartoesPorData();
			consultarItensDeUmCartao();
			consultarCartoesComMaisDeXItens();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		Util.desconectar();
		System.out.println("\nfim do programa !");
	}

	private void consultarCartoesPorData() {
		// TODO: consulta 1 - listar os Cartao de uma determinada data
	}

	private void consultarItensDeUmCartao() {
		// TODO: consulta 2 - listar os Itens de um determinado Cartao
	}

	private void consultarCartoesComMaisDeXItens() {
		// TODO: consulta 3 - listar os Cartao com mais de X itens
	}

	// =================================================
	public static void main(String[] args) {
		new Consultar();
	}
}
