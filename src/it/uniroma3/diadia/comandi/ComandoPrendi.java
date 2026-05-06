package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * prende un attrezzo dalla stanza e lo mette nella borsa
 * @param attrezzo
 */

public class ComandoPrendi implements Comando{
	private String attrezzo;
	private IO console;
	
	@Override
	public void esegui(Partita partita) {
		if(attrezzo==null)
			this.console.mostraMessaggio("Cosa vuoi prendere ?");
		else {
			Attrezzo a=partita.getStanzaCorrente().removeAttrezzo(this.attrezzo);
			if(a!=null && (a.getPeso() + partita.getGiocatore().getBorsa().getPeso())<= partita.getGiocatore().getBorsa().getPesoMax()){ // confrontiamo il peso massimo e il peso totale prendendo anche questo oggetto
				partita.getGiocatore().getBorsa().addAttrezzo(a);
			} else {
				partita.getStanzaCorrente().addAttrezzo(a);
			}
		}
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
		return "Comando Prendi";
	}

	@Override
	public void setIo(IO io) {
		this.console=io;	
	}
	
}
