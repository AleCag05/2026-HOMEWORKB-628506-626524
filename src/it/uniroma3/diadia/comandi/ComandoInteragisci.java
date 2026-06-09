package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoInteragisci extends AbstractComando{
	private String messaggio;
	
	@Override
	public void esegui(Partita partita) {
		AbstractPersonaggio per= partita.getStanzaCorrente().getPersonaggio();
		if(per!=null) {
			this.messaggio=per.agisci(partita);
			this.getIo().mostraMessaggio(messaggio);
		}
		else
			this.getIo().mostraMessaggio("Qua dentro non ce nessuno");
	}
	
}
