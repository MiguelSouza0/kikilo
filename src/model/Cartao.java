package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cartao {

	private long id;
	private LocalDateTime dataHora;
	private List<Item> listaDeItens = new ArrayList<Item>();
	private double valorCartao;

	public Cartao() {
	}

	public Cartao(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public List<Item> getListaDeItens() {
		return listaDeItens;
	}

	public void setListaDeItens(List<Item> listaDeItens) {
		this.listaDeItens = listaDeItens;
	}

	public double getValorCartao() {
		return valorCartao;
	}

	public void setValorCartao(double valorCartao) {
		this.valorCartao = valorCartao;
	}

	public void adicionarItem(Produto produto, double quantidade) {
		Item item = new Item(produto, quantidade);
		item.calcularValorItem();
		listaDeItens.add(item);
		valorCartao += item.getValorItem();
	}

}
