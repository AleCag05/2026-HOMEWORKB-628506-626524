package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoSaluta extends AbstractComando{
	private String messaggio;
	
	@Override
	public void esegui(Partita partita) {
		AbstractPersonaggio per= partita.getStanzaCorrente().getPersonaggio();
		if(per!=null) {
			this.messaggio=per.saluta();
			this.getIo().mostraMessaggio(messaggio);
		}
		else
			this.getIo().mostraMessaggio("Non ce nessuno da salutare");
	}
}
