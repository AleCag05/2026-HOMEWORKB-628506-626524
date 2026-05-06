package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

public class ComandoGuarda implements Comando{
	private IO console;
	@Override
	public void esegui(Partita partita) {
		this.console.mostraMessaggio(partita.getStanzaCorrente().toString());
		this.console.mostraMessaggio("Ti sono rimasti " + partita.getGiocatore().getCfu() + "  CFU da usare ");
	}

	@Override
	public void setParametro(String parametro) {
		//Non mi servono parametri 
		
	}

	@Override
	public String getParametro() {
		//non ho parametri
		return null;
	}

	@Override
	public String getNome() {
		return "Comando Guarda";
	}

	@Override
	public void setIo(IO io) {
		this.console=io;
		
	}
}
