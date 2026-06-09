package it.uniroma3.diadia.comandi;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import it.uniroma3.diadia.Partita;

/**
 * Stampa informazioni di aiuto.
 */

public class ComandoAiuto extends AbstractComando{
	@Override
	public void esegui(Partita partita) {
		StringBuilder aiuti = new StringBuilder();
		List<String> comandiTrovati = scansionaComandi();
		
		for(String nome : comandiTrovati) {
			aiuti.append(nome).append(" ");
		}
		
		this.getIo().mostraMessaggio(aiuti.toString());
	}

	/**
	 * Metodo "Magico" che legge fisicamente la cartella del package
	 * e trova tutti i file .class che rappresentano un Comando.
	 */
	private List<String> scansionaComandi() {
		List<String> nomiComandi = new ArrayList<>();
		String nomePackage = "it.uniroma3.diadia.comandi";
		
		// 1. Trasformiamo il nome del package in un percorso cartella (es. it/uniroma3/...)
		String percorso = nomePackage.replace('.', '/');
		
		// 2. Chiediamo a Java dove si trova questa cartella nel nostro PC
		URL risorsa = this.getClass().getClassLoader().getResource(percorso);
		
		if (risorsa != null) {
			// 3. Apriamo la cartella
			File cartella = new File(risorsa.getFile());
			
			// 4. Se la cartella esiste, leggiamo tutti i file al suo interno
			if (cartella.exists() && cartella.isDirectory()) {
				for (String nomeFile : cartella.list()) {
					// Vogliamo solo i file ".class" che iniziano con "Comando" 
					// ed escludiamo l'interfaccia "Comando.class" stessa o eventuali Abstract
					if (nomeFile.endsWith(".class") && 
						nomeFile.startsWith("Comando") && 
						!nomeFile.equals("Comando.class") &&
						!nomeFile.equals("ComandoNonValido.class")&&
						!nomeFile.contains("Test")) { //mi prendeva anche i test e quindi mi tocca aggiungere questa cosa
						
						// Togliamo "Comando" (7 lettere) dall'inizio e ".class" (6 lettere) dalla fine
						String nomePulito = nomeFile.substring(7, nomeFile.length() - 6).toLowerCase();
						nomiComandi.add(nomePulito);
					}
				}
			}
		}
		return nomiComandi;
	}
}
