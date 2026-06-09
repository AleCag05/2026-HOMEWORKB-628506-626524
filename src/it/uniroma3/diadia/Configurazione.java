package it.uniroma3.diadia;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configurazione {

	private static final String NOME_FILE_PROPERTIES = "diadia.properties";
	private static final int CFU_INIZIALI_DEFAULT = 20;
	private static final int PESO_MAX_BORSA_DEFAULT = 10;

	private static Properties prop = null;

	/**
	 * Metodo privato che carica il file properties. 
	 * Viene chiamato in automatico solo la prima volta che serve.
	 */
	private static void carica() {
		prop = new Properties();
		try {
			// Usiamo il ClassLoader per cercare il file logico, 
			// così funzionerà anche quando esporteremo il .jar!
			InputStream input = Configurazione.class.getClassLoader().getResourceAsStream(NOME_FILE_PROPERTIES);
			
			if (input != null) {
				prop.load(input);
			} else {
				System.err.println("File " + NOME_FILE_PROPERTIES + " non trovato. Uso i valori di default.");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static int getCFU() {
		if (prop == null) {
			carica();
		}
		// getProperty restituisce una String, quindi dobbiamo convertirla in intero.
		// Se la chiave non esiste, passiamo il valore di default come "paracadute"
		String cfu = prop.getProperty("cfu_iniziali", String.valueOf(CFU_INIZIALI_DEFAULT));
		return Integer.valueOf(cfu);
	}

	public static int getPesoMaxBorsa() {
		if (prop == null) {
			carica();
		}
		String peso = prop.getProperty("peso_max_borsa", String.valueOf(PESO_MAX_BORSA_DEFAULT));
		return Integer.valueOf(peso);
	}
}