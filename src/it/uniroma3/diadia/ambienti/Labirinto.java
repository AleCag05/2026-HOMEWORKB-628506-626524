package it.uniroma3.diadia.ambienti;


import java.util.HashMap;
import java.util.Map;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.Cane;
import it.uniroma3.diadia.personaggi.Mago;
import it.uniroma3.diadia.personaggi.Strega;

public class Labirinto {
	private Stanza entrata;
	private Stanza uscita;
	
	public Labirinto() {}
	
    /**
     * Crea tutte le stanze e le porte di collegamento
     */
    
    public Stanza StanzaInizioPartita() {
    	return this.entrata;
    }
    
	public Stanza getStanzaVincente() {
		return this.uscita;
	}
	
	public void setStanzaIniziale(Stanza s) {
		this.entrata=s;
	}
	
	public void setStanzaVincente(Stanza s) {
		this.uscita=s;
	}
	
	public static LabirintoBuilder newBuilder() {
		return new LabirintoBuilder();
	}
	
	
	
	
	
	
	public static class LabirintoBuilder {
		private Stanza ultimaUsata;
		private Labirinto labirinto;
		private Map<String, Stanza> mappa;
		
		public LabirintoBuilder(){
			this.labirinto=new Labirinto();
			this.mappa= new HashMap<>();
		}
		
		public Labirinto getLabirinto() {
			return this.labirinto;
		}
		
		public void salvaStanza(Stanza stanza) {
			if(!this.mappa.containsKey(stanza.getNome())) {
				this.mappa.put(stanza.getNome(), stanza);
				this.ultimaUsata=stanza;
			}else {
				this.ultimaUsata=this.mappa.get(stanza.getNome());
			}
		}
		
		public LabirintoBuilder addStanza(String nome) {
			Stanza stanza=new Stanza(nome);
			this.salvaStanza(stanza);
			return this;
		}
		
		public LabirintoBuilder addStanzaIniziale(String nome) {
			Stanza stanza = new Stanza(nome);
		    this.salvaStanza(stanza);
		    this.labirinto.entrata= this.ultimaUsata; 
		    return this;
		}
		
		public LabirintoBuilder addStanzaVincente(String nome) {
			Stanza vincente = new Stanza(nome);
		    this.salvaStanza(vincente);
		    this.labirinto.uscita=this.ultimaUsata; 
		    return this;
		}
		
		public LabirintoBuilder addStanzaBuia(String nome, String attrezzoPerVedere) {
			Stanza stanza = new StanzaBuia(nome, attrezzoPerVedere);
			this.salvaStanza(stanza);
			return this;
		}

		public LabirintoBuilder addStanzaBloccata(String nome, String direzioneBloccata, String attrezzoSbloccante) {
			Stanza stanza = new StanzaBloccata(nome, direzioneBloccata, attrezzoSbloccante);
			this.salvaStanza(stanza);
			return this;
		}

		public LabirintoBuilder addStanzaMagica(String nome, int sogliaMagica) {
			Stanza stanza = new StanzaMagica(nome, sogliaMagica);
			this.salvaStanza(stanza);
			return this;
		}
		
		public LabirintoBuilder addAttrezzo(String nome, int peso) {
			if (this.ultimaUsata != null) {
				Attrezzo attrezzo = new Attrezzo(nome, peso);
				this.ultimaUsata.addAttrezzo(attrezzo);
			}
			return this;
		}
		
		public LabirintoBuilder addAttrezzo(String nomeStanza, String nome, int peso) {
			Stanza s=this.mappa.get(nomeStanza);
			Attrezzo attrezzo=new Attrezzo(nome,peso);
			if(s!=null)
				s.addAttrezzo(attrezzo);
			return this;
		}
		
		public LabirintoBuilder addAdiacenza(String stanzaPartenza, String stanzaArrivo, String direzione) {
			Stanza partenza = this.mappa.get(stanzaPartenza);
			Stanza arrivo = this.mappa.get(stanzaArrivo);

			// Se esistono entrambe, le collego
			if (partenza != null && arrivo != null) {
				partenza.impostaStanzaAdiacente(direzione, arrivo);
			}
			
			return this;
		}
		
		public LabirintoBuilder addMago(String nomeStanza, String nome, String nomeDono, int pesoDono) {
			Stanza stanza = this.mappa.get(nomeStanza.trim());
			if (stanza != null) {
				Attrezzo dono = new Attrezzo(nomeDono, pesoDono);
				String presentazione = "Abra cadabra, sono il grande mago " + nome + "!";
		
				Mago mago = new Mago(nome, presentazione, dono); 
				stanza.setPersonaggio(mago);
			}
			return this;
		}

		public LabirintoBuilder addCane(String nomeStanza, String nome, String cibo, String nomePremio, int pesoPremio) {
			Stanza stanza = this.mappa.get(nomeStanza.trim());
			if (stanza != null) {
				Attrezzo premio = new Attrezzo(nomePremio, pesoPremio);
				
				Cane cane = new Cane(nome, cibo, premio);
				stanza.setPersonaggio(cane);
			}
			return this;
		}

		public LabirintoBuilder addStrega(String nomeStanza, String nome) {
			Stanza stanza = this.mappa.get(nomeStanza.trim());
			if (stanza != null) {
				String presentazione = "Hihihi, attento a te, sono la strega " + nome + "!";
				
				Strega strega = new Strega(nome, presentazione);
				stanza.setPersonaggio(strega);
			}
			return this;
		}
		
		// Corretto per restituire la Mappa come richiesto dai tuoi Test!
		public Map<String, Stanza> getListaStanze(){
			return this.mappa;
		}
	}
	
}
