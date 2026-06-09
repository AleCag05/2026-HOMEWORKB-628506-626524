package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;

public abstract class AbstractComando implements Comando{
	private String parametro;
	private IO console;
	
	abstract public void esegui (Partita partita);
	
	public void setParametro(String parametro) {
		this.parametro=parametro;
	}
	
	public String getParametro() {
		return this.parametro;
	}
	
	public String getNome() {
		return this.getClass().getSimpleName();
	}
	
	public void setIo(IO io) {
		this.console=io;
	}
	
	public IO getIo() {
		return this.console;
	}
}
