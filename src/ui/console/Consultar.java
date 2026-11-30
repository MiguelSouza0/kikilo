package ui.console;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: implementar as 3 consultas do tema em JPQL

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.EntityManager;
import model.Cartao;
import model.Item;
import repositorio.Util;

public class Consultar {
	private EntityManager manager;

	public Consultar() {
		try {
			Util.conectar();
			manager = Util.getManager();

			consultarCartoesPorData();
			consultarItensDeUmCartao();
			consultarCartoesComMaisDeXItens();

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

	// quais os cartoes na data X
	private void consultarCartoesPorData() {
		LocalDate data = LocalDate.of(2026, 9, 10);

		System.out.println("\n---cartoes na data " + data + ":");
		List<Cartao> cartoes = manager
				.createQuery("select c from Cartao c where c.data = :data order by c.id", Cartao.class)
				.setParameter("data", data)
				.getResultList();
		for (Cartao c : cartoes)
			System.out.println("id=" + c.getId() + ", data=" + c.getData() + ", valorCartao="
					+ String.format("%.2f", c.getValorCartao()));
	}

	// quais os itens do cartao X
	private void consultarItensDeUmCartao() {
		long id = 3;

		System.out.println("\n---itens do cartao id=" + id + ":");
		List<Item> itens = manager
				.createQuery("select i from Item i where i.cartao.id = :id order by i.id", Item.class)
				.setParameter("id", id)
				.getResultList();
		for (Item i : itens)
			System.out.println("produto=" + i.getProduto().getNome() + ", quantidade=" + String.format("%.3f", i.getQuantidade())
					+ ", valorItem=" + String.format("%.2f", i.getValorItem()));
	}

	// quais os cartoes com mais de X itens
	private void consultarCartoesComMaisDeXItens() {
		int x = 2;

		System.out.println("\n---cartoes com mais de " + x + " itens:");
		List<Cartao> cartoes = manager
				.createQuery("select c from Cartao c where size(c.listaDeItens) > :x order by c.id", Cartao.class)
				.setParameter("x", x)
				.getResultList();
		for (Cartao c : cartoes)
			System.out.println("id=" + c.getId() + ", data=" + c.getData() + ", qtdItens="
					+ c.getListaDeItens().size());
	}

	// =================================================
	public static void main(String[] args) {
		new Consultar();
	}
}
