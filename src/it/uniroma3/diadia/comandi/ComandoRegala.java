package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoRegala extends AbstractComando{

	@Override
	public void esegui(Partita partita) {
		if(partita.getGiocatore().getBorsa().hasAttrezzo(this.getParametro())) { //se questo Attrezzo è contenuto nella borsa
			Attrezzo a= partita.getGiocatore().getBorsa().removeAttrezzo(this.getParametro()); //tolgo l'attrezzo dalla borsa e lo salvo in a
			AbstractPersonaggio p= partita.getStanzaCorrente().getPersonaggio();
			String messaggio=p.riceviRegalo(a);
			this.getIo().mostraMessaggio(messaggio);
			if(p.getAttrezzoRegalo()!=null) {
				partita.getStanzaCorrente().addAttrezzo(p.getAttrezzoRegalo());
				p.setAttrezzoRegalo(null);
			}
		}
		
	}
	
}
