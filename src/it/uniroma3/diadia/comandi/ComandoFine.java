package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

public class ComandoFine implements Comando{
	@Override
	public void esegui(Partita partita) {
		partita.setFinita();
	}	
	
	@Override
	public void setParametro(String parametro) {
		// non ho bisogno di parametri
	}

	@Override
	public String getParametro() {
		//non ho parametri
		return null;
	}

	@Override
	public String getNome() {
		return "Comando Fine";
	}

	@Override
	public void setIo(IO io) {
		//non mi serve
		
	}
	
}
