package it.uniroma3.diadia.personaggi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StregaTest {

	private Strega strega;
	private Partita partita;

	@BeforeEach
	public void setUp() {
		// Creiamo un trilocale:
		// L'atrio è in mezzo.
		// A nord c'è una stanza PIENA di roba.
		// A sud c'è una stanza VUOTA.
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanza("StanzaPiena").addAttrezzo("spada", 1).addAttrezzo("scudo", 1)
				.addStanza("StanzaVuota")
				.addAdiacenza("Atrio", "StanzaPiena", "nord")
				.addAdiacenza("Atrio", "StanzaVuota", "sud")
				.getLabirinto();
		
		this.partita = new Partita(lab);
		this.strega = new Strega("Amelia", "Sono cattiva");
		this.partita.getStanzaCorrente().setPersonaggio(this.strega);
	}

	@Test
	public void testAgisciSalutata() {
		this.strega.saluta(); // Imposta haSalutato a true
		this.strega.agisci(this.partita);
		
		// Essendo stata salutata, mi deve portare nella stanza col MASSIMO di attrezzi
		assertEquals("StanzaPiena", this.partita.getStanzaCorrente().getNome());
	}

	@Test
	public void testAgisciNonSalutata() {
		// NON chiamo saluta()
		this.strega.agisci(this.partita);
		
		// Essendo maleducato, mi deve portare nella stanza col MINIMO di attrezzi
		assertEquals("StanzaVuota", this.partita.getStanzaCorrente().getNome());
	}

	@Test
	public void testRiceviRegalo() {
		Attrezzo osso = new Attrezzo("osso", 1);
		assertEquals("AHAHHAHAHAHAHA", this.strega.riceviRegalo(osso));
	}
}
