package model;

public class Produto {

	private long id;
	private String nome;
	private double preco;
	private boolean pesado;

	public Produto() {
	}

	public Produto(String nome, double preco, boolean pesado) {
		this.nome = nome;
		this.preco = preco;
		this.pesado = pesado;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public boolean isPesado() {
		return pesado;
	}

	public void setPesado(boolean pesado) {
		this.pesado = pesado;
	}

}
