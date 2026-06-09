package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * lascia un oggetto dalla borsa del giocatore e lo aggiunge alla stanza
 * @param attrezzo
 */

public class ComandoPosa extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		String attrezzo=this.getParametro();
		if(attrezzo==null)
			this.getIo().mostraMessaggio("Cosa vuoi lasciare?");

		Attrezzo a=partita.getGiocatore().getBorsa().removeAttrezzo(attrezzo);
		partita.getStanzaCorrente().addAttrezzo(a);
	}

}
