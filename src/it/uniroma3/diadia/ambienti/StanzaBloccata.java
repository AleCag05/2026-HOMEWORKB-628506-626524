package it.uniroma3.diadia.ambienti;

import java.util.List;
import java.util.Map;
import java.util.Set;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaBloccata extends Stanza{
	private String direzioneBloccata;
	private String oggettoSblocca;
	
	public StanzaBloccata(String nome, String direzioneBloccata, String oggettoSblocca) {
		super(nome);
		this.direzioneBloccata=direzioneBloccata;
		this.oggettoSblocca=oggettoSblocca;
	}
	
	@Override
	public Stanza getStanzaAdiacente(String direzione) {
		if(this.direzioneBloccata==direzione && !this.hasAttrezzo(this.oggettoSblocca)) { //se la direzione è quella bloccata e non ho l'oggetto
			return null;
		}else {
			
			Map<String,Stanza> stanze= this.getstanzeAdiacenti();
			return stanze.get(direzione);
		}
	}
	
	@Override
	public String getDescrizione() {
		if(this.hasAttrezzo(this.oggettoSblocca)) {
			return this.toString();
		}else {
			StringBuilder risultato = new StringBuilder();
	    	risultato.append(this.getNome()); 
	    	risultato.append("\nUscite: ");
	    	
	    	Set<String> dir= this.getDirezioni(); //contiene le direzioni
	    	List<Attrezzo> attrezziBloc=this.getAttrezziList();
	    	
	    	for (String direzione : dir)
	    		if (direzione!=null && direzione!=this.direzioneBloccata)
	    			risultato.append(" " + direzione);
	    	risultato.append("\nAttrezzi nella stanza: ");
	    	for (Attrezzo attrezzo : attrezziBloc) {
	    	if (attrezzo!=null)
	    			risultato.append(attrezzo.toString()+" ");
	    	}
	    	return risultato.toString();
		}
    }
	
}
