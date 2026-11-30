package model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "item20242370001")
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	// sem cascata: apagar um item nunca apaga o produto
	@ManyToOne(fetch = FetchType.LAZY)
	private Produto produto;

	private double quantidade;
	private double valorItem;

	@ManyToOne(fetch = FetchType.LAZY)
	private Cartao cartao;

	public Item() {
	}

	public Item(Produto produto, double quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}

	public long getId() {
		return id;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public double getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(double quantidade) {
		this.quantidade = quantidade;
	}

	public double getValorItem() {
		return valorItem;
	}

	public void setValorItem(double valorItem) {
		this.valorItem = valorItem;
	}

	public Cartao getCartao() {
		return cartao;
	}

	public void setCartao(Cartao cartao) {
		this.cartao = cartao;
	}

	public void calcularValorItem() {
		this.valorItem = produto.getPreco() * quantidade;
	}

}
