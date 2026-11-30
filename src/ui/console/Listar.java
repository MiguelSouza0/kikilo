package ui.console;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: listar todos os objetos do banco, incluindo seus relacionamentos

import java.util.List;

import jakarta.persistence.EntityManager;
import model.Cartao;
import model.Item;
import model.Produto;
import repositorio.Util;

public class Listar {
	private EntityManager manager;

	public Listar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			listarProdutos();
			listarItens();
			listarCartoes();

		} catch (Exception e) {
			System.out.println("problema: " + e.getMessage());
		}

		try {
			Util.desconectar();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("\nfim do programa !");
	}

	private void listarProdutos() {
		System.out.println("\n---listagem de produtos:");
		List<Produto> produtos = manager
				.createQuery("select p from Produto p order by p.id", Produto.class)
				.getResultList();
		for (Produto p : produtos)
			System.out.println("id=" + p.getId() + ", nome=" + p.getNome() + ", preco=" + p.getPreco()
					+ ", pesado=" + p.isPesado());
	}

	private void listarItens() {
		System.out.println("\n---listagem de itens:");
		List<Item> itens = manager
				.createQuery("select i from Item i order by i.id", Item.class)
				.getResultList();
		for (Item i : itens)
			System.out.println("id=" + i.getId() + ", cartao=" + i.getCartao().getId() + ", produto="
					+ i.getProduto().getNome() + ", quantidade=" + String.format("%.3f", i.getQuantidade())
					+ ", valorItem=" + String.format("%.2f", i.getValorItem()));
	}

	private void listarCartoes() {
		System.out.println("\n---listagem de cartoes:");
		List<Cartao> cartoes = manager
				.createQuery("select c from Cartao c order by c.id", Cartao.class)
				.getResultList();
		for (Cartao c : cartoes) {
			System.out.println("cartao id=" + c.getId() + ", data=" + c.getData() + ", valorCartao="
					+ String.format("%.2f", c.getValorCartao()));
			for (Item i : c.getListaDeItens())
				System.out.println("    item id=" + i.getId() + ", produto=" + i.getProduto().getNome()
						+ ", quantidade=" + String.format("%.3f", i.getQuantidade()) + ", valorItem=" + String.format("%.2f", i.getValorItem()));
		}
	}

	// =================================================
	public static void main(String[] args) {
		new Listar();
	}
}
