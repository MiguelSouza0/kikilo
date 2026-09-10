package appconsole;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

// Tarefa do projeto: implementar as 3 consultas do tema

import java.time.LocalDate;
import java.util.List;
import com.db4o.query.Query;
import model.Cartao;
import model.Item;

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
		LocalDate dataAlvo = LocalDate.of(2026, 9, 9);

		System.out.println("\n---cartoes na data " + dataAlvo + ":");
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		for (Cartao c : cartoes)
			if (c.getDataHora().toLocalDate().equals(dataAlvo))
				System.out.println("id=" + c.getId() + ", dataHora=" + c.getDataHora() + ", valorCartao="
						+ c.getValorCartao());
	}

	private void consultarItensDeUmCartao() {
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		Cartao cartao = cartoes.get(0);

		System.out.println("\n---itens do cartao id=" + cartao.getId() + ":");
		for (Item i : cartao.getListaDeItens())
			System.out.println("produto=" + i.getProduto().getNome() + ", quantidade=" + i.getQuantidade()
					+ ", valorItem=" + i.getValorItem());
	}

	private void consultarCartoesComMaisDeXItens() {
		int x = 1;

		System.out.println("\n---cartoes com mais de " + x + " itens:");
		Query q = manager.query();
		q.constrain(Cartao.class);
		List<Cartao> cartoes = q.execute();
		for (Cartao c : cartoes)
			if (c.getListaDeItens().size() > x)
				System.out.println("id=" + c.getId() + ", dataHora=" + c.getDataHora() + ", qtdItens="
						+ c.getListaDeItens().size());
	}

	// =================================================
	public static void main(String[] args) {
		new Consultar();
	}
}
