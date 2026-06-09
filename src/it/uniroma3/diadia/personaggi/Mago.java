package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Mago extends AbstractPersonaggio {
	private static final String MESSAGGIO_DONO = "Sei un vero simpaticone, "
			+ "con una mia magica azione, troverai un nuovo oggetto " + "per il tuo borsone!";
	private static final String MESSAGGIO_SCUSE = "Mi spiace, ma non ho piu' nulla...";
	private Attrezzo attrezzo;

	public Mago(String nome, String presentazione, Attrezzo attrezzo) {
		super(nome, presentazione);
		this.attrezzo = attrezzo;
	}

	@Override
	public String agisci(Partita partita) {// se interagisci ti regala un attrezzo
		String msg;
		if (this.attrezzo != null) {
			partita.getStanzaCorrente().addAttrezzo(this.attrezzo);
			this.attrezzo = null;
			msg = MESSAGGIO_DONO;
		} else {
			msg = MESSAGGIO_SCUSE;
		}
		return msg;
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzoRegalato) {//dimezza il peso dell'oggetto che gli regali
		if(attrezzoRegalato!=null) {
			Attrezzo nuovo= new Attrezzo(attrezzoRegalato.getNome(),attrezzoRegalato.getPeso()/2);
			this.setAttrezzoRegalo(nuovo);
			return "guarda che bel reaglo che ti faccio";
		}else return "non puoi regalarmi qualcosa che non hai!!";
	}
	
	
}
