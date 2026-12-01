package servico;

/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import model.Cartao;
import repositorio.Repositorio;
import repositorio.RepositorioCartao;

public class ServicoCartao {
	protected static RepositorioCartao repCartao = new RepositorioCartao();

	private ServicoCartao() {
	}

	// STRICT: rejeita datas inexistentes, como 31/02
	private static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
			.withResolverStyle(ResolverStyle.STRICT);

	public static Cartao localizar(int id) {
		return repCartao.localizar(id);
	}

	// o cartao nasce vazio; os itens sao lancados pelo ServicoItem
	public static Cartao cadastrar(String data) throws Exception {
		try {
			Repositorio.begin();

			LocalDate dt;
			try {
				// validar data
				dt = LocalDate.parse(data, formato);
			} catch (DateTimeParseException e) {
				throw new Exception("criar cartao - formato data invalido:" + data);
			}

			if (dt.isAfter(LocalDate.now()))
				throw new Exception("criar cartao - data nao pode ser futura:" + data);

			Cartao c = new Cartao(dt);

			repCartao.persistir(c);
			Repositorio.commit();
			return c;

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	// o valor do cartao e calculado a partir dos itens
	public static void alterar(int id, String data) throws Exception {
		try {
			Repositorio.begin();

			Cartao c = repCartao.localizar(id);
			if (c == null)
				throw new Exception("alterar cartao - cartao inexistente:" + id);

			LocalDate dt;
			try {
				// validar data
				dt = LocalDate.parse(data, formato);
			} catch (DateTimeParseException e) {
				throw new Exception("alterar cartao - formato data invalido:" + data);
			}

			if (dt.isAfter(LocalDate.now()))
				throw new Exception("alterar cartao - data nao pode ser futura:" + data);

			c.setData(dt);

			repCartao.atualizar(c);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	// os itens sao apagados em cascata; os produtos permanecem
	public static void apagar(int id) throws Exception {
		try {
			Repositorio.begin();

			Cartao c = repCartao.localizar(id);
			if (c == null)
				throw new Exception("apagar cartao - cartao inexistente:" + id);

			repCartao.deletar(c);
			Repositorio.commit();

		} catch (Exception e) {
			Repositorio.rollback();
			throw e;
		}
	}

	public static List<Cartao> listar() {
		return repCartao.listar();
	}

	public static List<Cartao> listarPorData(String data) throws Exception {
		LocalDate dt;
		try {
			dt = LocalDate.parse(data, formato);
		} catch (DateTimeParseException e) {
			throw new Exception("consultar cartao - formato data invalido:" + data);
		}

		return repCartao.listarPorData(dt);
	}

	public static List<Cartao> listarComMaisDeItens(int x) throws Exception {
		if (x < 0)
			throw new Exception("consultar cartao - quantidade negativa:" + x);

		return repCartao.listarComMaisDeItens(x);
	}
}
