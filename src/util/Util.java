package util;
/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhao Ayres
 **********************************/

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Util {
	private static EntityManager manager;
	private static EntityManagerFactory factory;
	private static final Logger logger = LogManager.getLogger(Util.class);

	public static void conectar() {
		if (manager != null)
			return; // ja tem uma conexao

		// ler arquivo util.properties
		Properties propriedades = new Properties();
		try {
			propriedades.load(Util.class.getResourceAsStream("/util/util.properties"));
		} catch (IOException | NullPointerException e) {
			throw new RuntimeException("arquivo /util/util.properties inexistente");
		}
		String sgbd = propriedades.getProperty("sgbd");
		String bd = propriedades.getProperty("bd");
		String usuario = propriedades.getProperty("usuario");
		String senha = propriedades.getProperty("senha");
		String ip = propriedades.getProperty("ip");

		// sobrescreve url/usuario/senha do persistence.xml com os dados do util.properties
		Map<String, String> config = new HashMap<>();
		config.put("jakarta.persistence.jdbc.url", "jdbc:" + sgbd + "://" + ip + ":5432/" + bd);
		config.put("jakarta.persistence.jdbc.user", usuario);
		config.put("jakarta.persistence.jdbc.password", senha);

		logger.info("----conectando " + sgbd + " ip=" + ip + " bd=" + bd);
		factory = Persistence.createEntityManagerFactory("hibernate-" + sgbd, config);
		manager = factory.createEntityManager();
		logger.info("-------- conectou banco de dados");
	}

	public static void desconectar() {
		if (manager != null && manager.isOpen()) {
			manager.close();
			factory.close();
			manager = null;
			logger.info("-------- desconectou banco de dados");
		}
	}

	public static EntityManager getManager() {
		return manager;
	}

}// fim da classe Util
