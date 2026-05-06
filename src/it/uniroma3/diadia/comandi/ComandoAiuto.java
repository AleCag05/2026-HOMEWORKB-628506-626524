package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

/**
 * Stampa informazioni di aiuto.
 */

public class ComandoAiuto implements Comando{
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa", "guarda"};
	private IO io;
	@Override
	public void esegui(Partita partita) {
		StringBuilder aiuti = new StringBuilder();
		for(int i=0; i< elencoComandi.length; i++) 
			aiuti.append(elencoComandi[i]).append(" ");
		this.io.mostraMessaggio(aiuti.toString());
		
	}

	@Override
	public void setParametro(String parametro) {
		//vuoto poichè non ho bisogno di nessun parametro
	}

	@Override
	public String getParametro() {
		return null;
	}

	@Override
	public String getNome() {
		return "Comando Aiuto";
	}

	@Override
	public void setIo(IO io) {
		this.io=io;
	}
	
}
