package model;

public class Item {

	private long id;
	private Produto produto;
	private double quantidade;
	private double valorItem;

	public Item() {
	}

	public Item(Produto produto, double quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public void calcularValorItem() {
		this.valorItem = produto.getPreco() * quantidade;
	}

}
