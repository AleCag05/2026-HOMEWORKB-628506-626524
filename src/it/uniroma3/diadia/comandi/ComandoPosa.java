package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * lascia un oggetto dalla borsa del giocatore e lo aggiunge alla stanza
 * @param attrezzo
 */

public class ComandoPosa implements Comando{
	private String attrezzo;
	private IO console;
	
	@Override
	public void esegui(Partita partita) {
		if(attrezzo==null)
			this.console.mostraMessaggio("Cosa vuoi lasciare?");

		Attrezzo a=partita.getGiocatore().getBorsa().removeAttrezzo(attrezzo);
		partita.getStanzaCorrente().addAttrezzo(a);
	}

	@Override
	public void setParametro(String parametro) {
		this.attrezzo=parametro;
		
	}

	@Override
	public String getParametro() {
		return this.attrezzo;
	}

	@Override
	public String getNome() {
		return "Comando Posa";
	}

	@Override
	public void setIo(IO io) {
		this.console=io;
	}

}
