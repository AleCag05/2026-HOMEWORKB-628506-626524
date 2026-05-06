package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

public class ComandoNonValido implements Comando{
	private IO console;
	
	@Override
	public void esegui(Partita partita) {
		this.console.mostraMessaggio("Comando sconosciuto");
	}

	@Override
	public void setParametro(String parametro) {}

	@Override
	public String getParametro() {
		return null; // non ho parametri
	}

	@Override
	public String getNome() {
		return "Comando Non Valido";
	}

	@Override
	public void setIo(IO io) {
		this.console=io;
		
	}
	
}
