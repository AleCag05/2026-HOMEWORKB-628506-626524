package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Cane extends AbstractPersonaggio{
	private String ciboPreferito;
	private Attrezzo perRegalo;
	public Cane(String nome, String ciboPreferito, Attrezzo perRegalo) {
		super(nome, "bau bau");
		this.ciboPreferito=ciboPreferito;
		this.perRegalo=perRegalo;
	}

	@Override
	public String agisci(Partita partita) { //se interagisci ti morde e ti toglie un cfu
		int cfu=partita.getGiocatore().getCfu();
		partita.getGiocatore().setCfu(cfu-1);
		return "BAU";
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo) {// se gli ha dato il suo cibo preferito rilascia un oggetto
		if(attrezzo.getNome().equals(ciboPreferito)) {
				this.setAttrezzoRegalo(perRegalo);
		}
		return null;
	}
	
}
