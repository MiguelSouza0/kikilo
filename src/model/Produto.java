package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "produto20242370019")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
