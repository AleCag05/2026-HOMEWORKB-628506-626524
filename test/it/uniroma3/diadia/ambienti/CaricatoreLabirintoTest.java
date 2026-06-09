package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import java.io.StringReader;

import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.personaggi.Cane;
import it.uniroma3.diadia.personaggi.Mago;
import it.uniroma3.diadia.personaggi.Strega;

public class CaricatoreLabirintoTest {

	// file fittizi

	private String monolocale = 
			"Stanze: salotto\n" +
			"Inizio: salotto\n" +
			"Vincente: salotto\n" +
			"Attrezzi: spada 5 salotto\n" +
			"Uscite: \n";

	private String bilocale = 
			"Stanze: atrio, uscita\n" +
			"Inizio: atrio\n" +
			"Vincente: uscita\n" +
			"Attrezzi: lanterna 3 atrio\n" +
			"Uscite: atrio nord uscita, uscita sud atrio\n";

	private String labirintoCompleto = 
			"Stanze: Atrio normale, N11 magica 3, Cantina buia lanterna, Bagno bloccata nord chiave\n" +
			"Inizio: Atrio\n" +
			"Vincente: N11\n" +
			"Attrezzi: spada 5 Atrio\n" +
			"Uscite: Atrio nord N11, Atrio sud Cantina, Atrio est Bagno\n" +
			"Personaggi: mago Merlino bacchetta 3 Atrio, cane Fido croccantini osso 2 Cantina, strega Amelia N11\n";



	@Test
	public void testCaricaMonolocale() {
		CaricatoreLabirinto c = new CaricatoreLabirinto(new StringReader(monolocale));
		c.carica();
		
		assertEquals("salotto", c.StanzaInizioPartita().getNome());
		assertEquals("salotto", c.getStanzaVincente().getNome());
		assertTrue(c.StanzaInizioPartita().hasAttrezzo("spada"), "La spada non è stata inserita nel salotto");
	}

	@Test
	public void testCaricaBilocale() {
		CaricatoreLabirinto c = new CaricatoreLabirinto(new StringReader(bilocale));
		c.carica();
		
		assertEquals("atrio", c.StanzaInizioPartita().getNome());
		assertEquals("uscita", c.getStanzaVincente().getNome());
		
		// Verifichiamo che la porta sia stata costruita bene
		assertEquals("uscita", c.StanzaInizioPartita().getStanzaAdiacente("nord").getNome());
	}

	// ==========================================
	// 3. TEST AVANZATI (Stanze speciali e personaggi)
	// ==========================================

	@Test
	public void testCaricamentoStanzeSpeciali() {
		CaricatoreLabirinto c = new CaricatoreLabirinto(new StringReader(labirintoCompleto));
		c.carica();
		
		Stanza atrio = c.StanzaInizioPartita();
		
		// Navighiamo nelle stanze usando le porte dall'Atrio
		Stanza stanzaNord = atrio.getStanzaAdiacente("nord");
		Stanza stanzaSud = atrio.getStanzaAdiacente("sud");
		Stanza stanzaEst = atrio.getStanzaAdiacente("est");
		
		// Verifichiamo i nomi
		assertEquals("N11", stanzaNord.getNome());
		assertEquals("Cantina", stanzaSud.getNome());
		assertEquals("Bagno", stanzaEst.getNome());
		
		// Verifichiamo CHE TIPO di stanze sono state create
		assertEquals(StanzaMagica.class, stanzaNord.getClass(), "La stanza N11 dovrebbe essere magica");
		assertEquals(StanzaBuia.class, stanzaSud.getClass(), "La stanza Cantina dovrebbe essere buia");
		assertEquals(StanzaBloccata.class, stanzaEst.getClass(), "La stanza Bagno dovrebbe essere bloccata");
	}

	@Test
	public void testCaricamentoPersonaggi() {
		CaricatoreLabirinto c = new CaricatoreLabirinto(new StringReader(labirintoCompleto));
		c.carica();
		
		Stanza atrio = c.StanzaInizioPartita();
		Stanza cantina = atrio.getStanzaAdiacente("sud");
		Stanza n11 = atrio.getStanzaAdiacente("nord");
		
		// 1. Verifichiamo il Mago nell'Atrio
		assertNotNull(atrio.getPersonaggio(), "Nell'atrio dovrebbe esserci un personaggio");
		assertEquals(Mago.class, atrio.getPersonaggio().getClass());
		assertEquals("Merlino", atrio.getPersonaggio().getNome());
		
		// 2. Verifichiamo il Cane nella Cantina
		assertNotNull(cantina.getPersonaggio(), "Nella cantina dovrebbe esserci un personaggio");
		assertEquals(Cane.class, cantina.getPersonaggio().getClass());
		assertEquals("Fido", cantina.getPersonaggio().getNome());
		
		// 3. Verifichiamo la Strega in N11
		assertNotNull(n11.getPersonaggio(), "In N11 dovrebbe esserci un personaggio");
		assertEquals(Strega.class, n11.getPersonaggio().getClass());
		assertEquals("Amelia", n11.getPersonaggio().getNome());
	}
	
	@Test
	public void testNessunPersonaggioInBagno() {
		CaricatoreLabirinto c = new CaricatoreLabirinto(new StringReader(labirintoCompleto));
		c.carica();
		
		Stanza atrio = c.StanzaInizioPartita();
		Stanza bagno = atrio.getStanzaAdiacente("est");
		
		// Nel nostro file di testo non abbiamo messo personaggi nel bagno
		assertNull(bagno.getPersonaggio(), "Il bagno dovrebbe essere vuoto");
	}
}