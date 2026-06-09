package it.uniroma3.diadia;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class IOSimulator implements IO {

	private List<String> righeDaLeggere;
	private String RigaCorrente;
	private int nIterazione;
	private Iterator<String> i;
	private Map<String, List<String>> messaggiStampati;

	public IOSimulator(String... righeDaLeggere) {
		this.righeDaLeggere = new LinkedList<>();
		this.nIterazione=0;
		this.messaggiStampati = new LinkedHashMap<>();
		this.RigaCorrente = "MESSAGGI_INIZIALI_0"; // mi serve perchè il primo messaggio stampato non viene stampato dopo una richiesta
		
		for(String s:righeDaLeggere) { //Per aggiungere le cose dell'array alla lista
			this.righeDaLeggere.add(s);
		}
		
		this.i= this.righeDaLeggere.iterator();
		
	}

	@Override
	public String leggiRiga() { //legge le righe che vengono scritte dall'utente come comando
		String riga = null;
		if(i.hasNext()) { //ho usato un iteratore per rendere il codice più pulito
			riga= this.i.next();
			this.nIterazione++;
			
			this.RigaCorrente= riga+this.nIterazione;
			this.messaggiStampati.put(this.RigaCorrente, null); // VER
		}
		return riga;
	}
	
	@Override
	public void mostraMessaggio(String messaggio) {//invece che mostrare il messaggio a video viene salvato dentro messaggiStampati
		if(messaggio!=null) {
			if(this.messaggiStampati.get(this.RigaCorrente)==null) { //se non esiste questa chiave allora crea una nuova lista e associala
																	 //mi serve perche alcune volte un solo comando usa più volte il metodo
				List<String> nuova= new LinkedList<>();
				this.messaggiStampati.put(this.RigaCorrente, nuova);
			}
			
			this.messaggiStampati.get(this.RigaCorrente).add(messaggio);
		}

	}
	
	public Map<String, List<String>> getMessaggiStampati() { //mi restituisce tutti i metodi stampati
		return this.messaggiStampati;
	}
	
	public boolean hasMessaggio(String messaggioAtteso) { //controlla nei messaggi salvati se ce almeno una volta la parola cercata
		for(List<String> l: this.messaggiStampati.values()) { //prima prendo le liste , poi controllo dentro tutte le singole liste
			if(l!=null) {
				for(String s: l) {
					if(s.contains(messaggioAtteso)) return true;
				}
			}
		}
		return false;
	}
	
}