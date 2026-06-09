package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class ComandoPrendiTest {
	private Comando comando;
	private Partita partita;
	private Attrezzo attrezzo; 
	
	@BeforeEach
	public void setUp() {
		Labirinto.LabirintoBuilder l= Labirinto.newBuilder(); 
		this.comando = new ComandoPrendi();
		this.partita= new Partita(l.addStanzaIniziale("Salotto").getLabirinto());
		this.attrezzo= new Attrezzo("tasto",5);
	}
	
    @Test
    public void testPrendiAttrezzoPresenteInStanza() {
        
    	this.partita.getStanzaCorrente().addAttrezzo(this.attrezzo); //aggiungo l'attrezzo nella stanza
    	comando.setParametro(this.attrezzo.getNome());
        comando.esegui(this.partita);
        
        assertTrue(this.partita.getGiocatore().getBorsa().hasAttrezzo(this.attrezzo.getNome())); //l'oggetto deve stare in borsa
        assertNull(partita.getStanzaCorrente().removeAttrezzo(this.attrezzo.getNome())); //e non più all'interno della stanza
    }

    @Test
    public void testPrendiAttrezzoNonPresente() {
    	comando.setParametro("tasto");
        comando.esegui(partita); // La stanza non contiene il tasto, eseguiamo il comando
        assertFalse(partita.getGiocatore().getBorsa().hasAttrezzo("tasto"));// La borsa deve continuare a non avere l'attrezzo
    }
    
    @Test
    public void testPrendiAttrezzoTroppoPesante() {
        Attrezzo ancora = new Attrezzo("ancora", this.partita.getGiocatore().getBorsa().getPesoMax()+2);
        this.partita.getStanzaCorrente().addAttrezzo(ancora);
        this.comando.setParametro(ancora.getNome());
        
        this.comando.esegui(this.partita);
        
        // L'attrezzo non deve entrare in borsa perché supera il limite di peso
        assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo(ancora.getNome()));
        // L'attrezzo deve essere rimasto nella stanza
        assertTrue(this.partita.getStanzaCorrente().hasAttrezzo(ancora.getNome()));
    }
}

