package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: listar todos os objetos do banco, incluindo seus relacionamentos

import java.util.List;
import com.db4o.query.Query;
import model.Cartao;
import model.Item;

import com.db4o.ObjectContainer;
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
		System.out.println("\n---listagem de cartoes:");
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		for (Cartao c : cartoes) {
			System.out.println("cartao id=" + c.getId() + ", dataHora=" + c.getDataHora() + ", valorCartao="
					+ c.getValorCartao());
			for (Item i : c.getListaDeItens())
				System.out.println("    item id=" + i.getId() + ", produto=" + i.getProduto().getNome()
						+ ", quantidade=" + i.getQuantidade() + ", valorItem=" + i.getValorItem());
		}
	}

	// =================================================
	public static void main(String[] args) {
		new Listar();
	}
}
