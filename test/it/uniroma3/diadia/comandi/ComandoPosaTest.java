package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class ComandoPosaTest {
	private Comando comando;
	private Partita partita;
	private Attrezzo attrezzo; 
	
	@BeforeEach
	public void setUp() {
		Labirinto.LabirintoBuilder l= Labirinto.newBuilder(); 
		this.comando = new ComandoPosa();
		this.partita= new Partita(l.addStanzaIniziale("salotto").getLabirinto());
		this.attrezzo= new Attrezzo("tasto",5);
	}
	
	@Test
	void testEsegui_oggettoInBorsa() { //posa l'attrezzo presente in borsa
		this.partita.getGiocatore().getBorsa().addAttrezzo(this.attrezzo);
		
		comando.setParametro(attrezzo.getNome());
		comando.esegui(partita);
		assertEquals(this.partita.getStanzaCorrente().removeAttrezzo("tasto"), this.attrezzo); //se lo riesce a rimuovere allora vuol dire che l'oggetto era stato aggiunto dal Comando posa
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("tasto")); // se non è presente in borsa vuol dire che è stato posato
	}
	
	@Test
	void testEsegui_oggetto_NON_InBorsa() { // Posa un oggetto che non è in borsa 
		this.partita.getGiocatore().getBorsa().addAttrezzo(this.attrezzo);
		
		comando.setParametro("inesistente");
		comando.esegui(partita);
		assertNull(this.partita.getStanzaCorrente().removeAttrezzo("inesistente")); //Non dovrebbe esserci l'oggetto quindi il metodo ritorna NUll
	}
	
}
