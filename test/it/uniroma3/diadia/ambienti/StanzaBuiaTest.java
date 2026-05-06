package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaBuiaTest {

	private StanzaBuia stanza;
	private Attrezzo lanterna;

	@BeforeEach
	public void setUp() {
		// Creiamo un monolocale buio
		this.stanza = new StanzaBuia("Cantina", "lanterna");
		this.lanterna = new Attrezzo("lanterna", 1);
	}

	@Test
	public void testGetDescrizioneSenzaAttrezzo() {
		// Senza la lanterna, mi aspetto la stringa del buio pesto
		String descrizione = this.stanza.getDescrizione();
		assertEquals("qui c'è buio pesto", descrizione);
	}

	@Test
	public void testGetDescrizioneConAttrezzo() {
		// Aggiungo l'attrezzo chiave
		this.stanza.addAttrezzo(this.lanterna);
		String descrizione = this.stanza.getDescrizione();
		
		// Con la lanterna, non deve più dirmi che c'è buio pesto
		assertNotEquals("qui c'è buio pesto", descrizione);
	}
}

