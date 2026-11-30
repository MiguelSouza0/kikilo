package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

@Entity
@Table(name = "cartao20242370001")
public class Cartao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private LocalDate data;

	// cascata total: itens sao gravados/apagados junto com o cartao
	// orphanRemoval: item removido da lista e apagado do banco (nao fica orfao)
	@OneToMany(mappedBy = "cartao", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id")
	private List<Item> listaDeItens = new ArrayList<Item>();

	private double valorCartao;

	public Cartao() {
	}

	public Cartao(LocalDate data) {
		this.data = data;
	}

	public long getId() {
		return id;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public List<Item> getListaDeItens() {
		return listaDeItens;
	}

	public double getValorCartao() {
		return valorCartao;
	}

	public void setValorCartao(double valorCartao) {
		this.valorCartao = valorCartao;
	}

	public Item adicionarItem(Produto produto, double quantidade) {
		Item item = new Item(produto, quantidade);
		item.calcularValorItem();
		item.setCartao(this);
		listaDeItens.add(item);
		valorCartao += item.getValorItem();
		return item;
	}

	// recalcula o valor do item e mantem o total do cartao consistente
	public void alterarItem(Item item, Produto produto, double quantidade) {
		valorCartao -= item.getValorItem();
		item.setProduto(produto);
		item.setQuantidade(quantidade);
		item.calcularValorItem();
		valorCartao += item.getValorItem();
	}

	public void removerItem(Item item) {
		listaDeItens.remove(item);
		item.setCartao(null);
		valorCartao -= item.getValorItem();
	}

}
