package it.uniroma3.diadia.personaggi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class CaneTest {

	private Cane cane;
	private Partita partita;
	private Attrezzo premio;

	@BeforeEach
	public void setUp() {
		Labirinto lab = Labirinto.newBuilder().addStanzaIniziale("Giardino").getLabirinto();
		this.partita = new Partita(lab);
		
		this.premio = new Attrezzo("collare", 1);
		this.cane = new Cane("Fido", "croccantini", this.premio);
		this.partita.getStanzaCorrente().setPersonaggio(this.cane);
	}

	@Test
	public void testAgisciToglieCfu() {
		int cfuIniziali = this.partita.getGiocatore().getCfu();
		
		this.cane.agisci(this.partita);
		
		// Il cane morde, i CFU devono diminuire di 1
		assertEquals(cfuIniziali - 1, this.partita.getGiocatore().getCfu());
	}

	@Test
	public void testRiceviRegaloCiboGiusto() {
		Attrezzo cibo = new Attrezzo("croccantini", 1);
		this.cane.riceviRegalo(cibo);
		
		// 1. Il collare NON è ancora caduto nella stanza (ci penserà il ComandoRegala!)
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("collare"));
		
		// 2. Il cane ha preparato il suo premio per noi
		assertNotNull(this.cane.getAttrezzoRegalo(), "Il cane dovrebbe aver preparato il premio da rilasciare");
		assertEquals("collare", this.cane.getAttrezzoRegalo().getNome());
	}

	@Test
	public void testRiceviRegaloCiboSbagliato() {
		Attrezzo schifezza = new Attrezzo("sasso", 2);
		this.cane.riceviRegalo(schifezza);
		
		// Il cane non ha gradito, non deve esserci il collare a terra
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("collare"));
	}
}
