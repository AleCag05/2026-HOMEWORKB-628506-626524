package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaBloccataTest {

	private StanzaBloccata stanzaChiusa;
	private Stanza stanzaOltreIlCancello;
	private Attrezzo chiave;

	@BeforeEach
	public void setUp() {
		// Creo il bilocale
		this.stanzaChiusa = new StanzaBloccata("Stanza col Cancello", "nord", "chiave");
		this.stanzaOltreIlCancello = new Stanza("Giardino");
		
		// Collego le stanze
		this.stanzaChiusa.impostaStanzaAdiacente("nord", this.stanzaOltreIlCancello);
		
		this.chiave = new Attrezzo("chiave", 1);
	}

	@Test
	public void testGetStanzaAdiacenteDirezioneBloccataSenzaAttrezzo() {
		// Senza chiave, provo ad andare a nord e mi aspetto null (perché bloccato)
		assertNull(this.stanzaChiusa.getStanzaAdiacente("nord"));
	}

	@Test
	public void testGetStanzaAdiacenteDirezioneBloccataConAttrezzo() {
		// Metto la chiave nella stanza
		this.stanzaChiusa.addAttrezzo(this.chiave);
		
		// Ora la direzione nord dovrebbe restituirmi il Giardino
		assertEquals(this.stanzaOltreIlCancello, this.stanzaChiusa.getStanzaAdiacente("nord"));
	}

	@Test
	public void testGetStanzaAdiacenteDirezioneSbloccata() {
		// Creo un'altra direzione che non è bloccata
		Stanza stanzaLibera = new Stanza("Corridoio");
		this.stanzaChiusa.impostaStanzaAdiacente("sud", stanzaLibera);
		
		//deve funzionare
		assertEquals(stanzaLibera, this.stanzaChiusa.getStanzaAdiacente("sud"));
	}

	@Test
	public void testGetDescrizioneSenzaAttrezzo() {
		// La descrizione non deve mostrare l'uscita "nord" se è bloccata
		String descrizione = this.stanzaChiusa.getDescrizione();
		assertFalse(descrizione.contains("nord"));
	}

	@Test
	public void testGetDescrizioneConAttrezzo() {
		//sblocco la direzione
		this.stanzaChiusa.addAttrezzo(this.chiave);
		
		// La descrizione ora deve mostrare l'uscita "nord"
		String descrizione = this.stanzaChiusa.getDescrizione();
		assertTrue(descrizione.contains("nord"));
	}
}
