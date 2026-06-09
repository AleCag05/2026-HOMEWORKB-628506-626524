package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * prende un attrezzo dalla stanza e lo mette nella borsa
 * @param attrezzo
 */

public class ComandoPrendi extends AbstractComando{

	@Override
	public void esegui(Partita partita) {
		String attrezzo= this.getParametro();
		if(attrezzo==null)
			this.getIo().mostraMessaggio("Cosa vuoi prendere ?");
		else {
			Attrezzo a=partita.getStanzaCorrente().removeAttrezzo(attrezzo);
			if(a!=null && (a.getPeso() + partita.getGiocatore().getBorsa().getPeso())<= partita.getGiocatore().getBorsa().getPesoMax()){ // confrontiamo il peso massimo e il peso totale prendendo anche questo oggetto
				partita.getGiocatore().getBorsa().addAttrezzo(a);
			} else {
				partita.getStanzaCorrente().addAttrezzo(a);
			}
		}
	}
}
