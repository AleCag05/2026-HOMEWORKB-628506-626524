package it.uniroma3.diadia.ambienti;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

/**
 * Classe Stanza - una stanza in un gioco di ruolo.
 * Una stanza e' un luogo fisico nel gioco.
 * E' collegata ad altre stanze attraverso delle uscite.
 * Ogni uscita e' associata ad una direzione.
 * 
 * @author docente di POO 
 * @see Attrezzo
 * @version base
*/

public class Stanza {
	static final private int NUMERO_MASSIMO_DIREZIONI = 4;
	private String nome;
    private Map<String,Attrezzo> attrezzi;    
    private Map<String, Stanza> stanzeAdiacenti;
    int nDirezioni;
    private AbstractPersonaggio personaggio;
    
    /**
     * Crea una stanza. Non ci sono stanze adiacenti, non ci sono attrezzi.
     * @param nome il nome della stanza
     */
    public Stanza(String nome) {
        this.nome = nome;
        this.stanzeAdiacenti = new HashMap<>();
        this.attrezzi = new HashMap<>();
        this.nDirezioni=0;
    }

    /**
     * Imposta una stanza adiacente.
     *
     * @param direzione direzione in cui sara' posta la stanza adiacente.
     * @param stanza stanza adiacente nella direzione indicata dal primo parametro.
     */
    public void impostaStanzaAdiacente(String direzione, Stanza stanza) {
    	if(this.nDirezioni<NUMERO_MASSIMO_DIREZIONI) {
    		this.stanzeAdiacenti.put(direzione, stanza);
    		this.nDirezioni++;
    	}
    }

    /**
     * Restituisce la stanza adiacente nella direzione specificata
     * @param direzione
     */
	public Stanza getStanzaAdiacente(String direzione) {
        return this.stanzeAdiacenti.get(direzione);
	}

    /**
     * Restituisce la nome della stanza.
     * @return il nome della stanza
     */
    public String getNome() {
        return this.nome;
    }
    
    public int getnumeroStanzeAdiacenti() {
    	int n=0;
    	Iterator <Stanza> i= this.stanzeAdiacenti.values().iterator();
    	while(i.hasNext()) {
    		n++;
    	}
    	return n;
    }
    
    public Map<String,Stanza> getstanzeAdiacenti() {
    	return this.stanzeAdiacenti;
    }
    
    /**
     * Restituisce la descrizione della stanza.
     * @return la descrizione della stanza
     */
    public String getDescrizione() {
        return this.toString();
    }

    /**
     * Restituisce la collezione di attrezzi presenti nella stanza.
     * @return la collezione di attrezzi nella stanza.
     */
    public List<Attrezzo> getAttrezziList() {
    	return new ArrayList<>(this.attrezzi.values());
    }
    
    public Map<String, Attrezzo> getAttrezzi() {
        return this.attrezzi;
    }
    /**
     * Restituisce il numero di attrezzi
     */
    public int getNumeroAttrezzi() {
    	int n=0;
    	for(Attrezzo a: this.attrezzi.values()) {
    		n++;
    	}
    	return n;
    }
    
    /**
     * Mette un attrezzo nella stanza.
     * @param attrezzo l'attrezzo da mettere nella stanza.
     * @return true se riesce ad aggiungere l'attrezzo, false atrimenti.
     */
    public boolean addAttrezzo(Attrezzo attrezzo) {
    	if(attrezzo==null) return false;
    	this.attrezzi.put(attrezzo.getNome(),attrezzo);
        return true;
    }
    
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}
    public boolean hasAttrezzo(String nomeA) {
    	return this.attrezzi.containsKey(nomeA);
    }
    
    public Attrezzo removeAttrezzo(String nomeAttrezzo) {
    	return this.attrezzi.remove(nomeAttrezzo);
	}
    
    public void setPersonaggio(AbstractPersonaggio personaggio) { //questi due metodi servono per aggiungere un personaggio nella stanza
    	this.personaggio = personaggio;
    }
    public AbstractPersonaggio getPersonaggio() {
    	return this.personaggio;
    }
    
   /**
	* Restituisce una rappresentazione stringa di questa stanza,
	* stampadone la descrizione, le uscite e gli eventuali attrezzi contenuti
	* @return la rappresentazione stringa
	*/
    public String toString() {
    	StringBuilder risultato = new StringBuilder();
    	risultato.append(this.nome); 
    	risultato.append("\nUscite: ");
    	
    	for (String direzione : this.stanzeAdiacenti.keySet())
    		risultato.append(" " + direzione);
    	
    	risultato.append("\nAttrezzi nella stanza: ");
    	
    	for (Attrezzo attrezzo : this.attrezzi.values())
    		risultato.append(attrezzo.toString()+" ");
    	
    	if(this.getPersonaggio()!=null) {
    		risultato.append("\nPersonaggio: "+this.getPersonaggio().getNome());
    	}
    	
    	return risultato.toString();
    }

    
	public Set<String> getDirezioni() {
	    return this.stanzeAdiacenti.keySet();
    }
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || !(o instanceof Stanza)) return false;
		Stanza that = (Stanza) o;
		// Due stanze sono uguali se hanno lo stesso nome
		return this.getNome().equals(that.getNome());
	}

	@Override
	public int hashCode() {
		return this.getNome().hashCode();
	}

}