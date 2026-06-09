package it.uniroma3.diadia.personaggi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class MagoTest {

	private Mago mago;
	private Partita partita;
	private Attrezzo attrezzoMago;

	@BeforeEach
	public void setUp() {
		Labirinto lab = Labirinto.newBuilder().addStanzaIniziale("Atrio").getLabirinto();
		this.partita = new Partita(lab);
		this.attrezzoMago = new Attrezzo("bacchetta", 2);
		this.mago = new Mago("Merlino", "Ciao", this.attrezzoMago);
		this.partita.getStanzaCorrente().setPersonaggio(this.mago);
	}

	@Test
	public void testAgisciPrimaVolta() {
		this.mago.agisci(this.partita);
		// Il mago deve aver posato la bacchetta nella stanza
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("bacchetta"));
	}

	@Test
	public void testAgisciSecondaVolta() {
		this.mago.agisci(this.partita); // Prima volta (posa)
		String msg = this.mago.agisci(this.partita); // Seconda volta
		
		// Deve restituire le scuse e non aggiungere copie dell'attrezzo
		assertTrue(msg.contains("non ho piu' nulla"));
	}

	@Test
	public void testRiceviRegaloModificaPeso() {
		Attrezzo incudine = new Attrezzo("incudine", 10);
		this.mago.riceviRegalo(incudine);
		
		// 1. L'oggetto NON è nella stanza
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("incudine"));
		
		// 2. L'oggetto è stato salvato nel personaggio per essere ritirato dal Comando!
		assertNotNull(this.mago.getAttrezzoRegalo(), "Il mago dovrebbe aver preparato un regalo");
		assertEquals("incudine", this.mago.getAttrezzoRegalo().getNome());
		assertEquals(5, this.mago.getAttrezzoRegalo().getPeso(), "Il peso dovrebbe essere dimezzato");
	}
	
	@Test
	public void testRiceviRegaloNull() {
		String msg = this.mago.riceviRegalo(null);
		assertEquals("non puoi regalarmi qualcosa che non hai!!", msg);
	}
}