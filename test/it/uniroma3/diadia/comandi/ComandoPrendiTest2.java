package it.uniroma3.diadia.comandi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPrendiTest2 {

	private Partita partita;
	private Comando comandoPrendi;
	private IOSimulator io;

	@Before
	public void setUp() {
		this.comandoPrendi = new ComandoPrendi();
		this.io = new IOSimulator();
		this.comandoPrendi.setIo(this.io);
	}

	@Test
	public void testPrendiAttrezzoPresente() {
		// Fixture: Stanza con un attrezzo leggero
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio").addAttrezzo("osso", 2)
				.addStanzaVincente("Uscita")
				.getLabirinto();
		this.partita = new Partita(lab);

		this.comandoPrendi.setParametro("osso");
		this.comandoPrendi.esegui(this.partita);

		// Verifiche: L'osso è nella borsa e NON è più nella stanza
		assertTrue(this.partita.getGiocatore().getBorsa().hasAttrezzo("osso"));
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("osso"));
	}

	@Test
	public void testPrendiAttrezzoTroppoPesante() {
		// Fixture: Stanza con un attrezzo da 15kg (la borsa tiene max 10kg di default)
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Atrio")
				.getLabirinto();
		this.partita = new Partita(lab);
		Attrezzo a=new Attrezzo("incudine", this.partita.getGiocatore().getBorsa().getPesoMax()+3);
		lab.getStanzaVincente().addAttrezzo(a);
		this.comandoPrendi.setParametro("incudine");
		this.comandoPrendi.esegui(this.partita);

		// Verifiche: L'incudine NON è nella borsa ed è rimasta nella stanza
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("incudine"));
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("incudine"));
	}

	@Test
	public void testPrendiAttrezzoAssente() {
		// Fixture: Stanza vuota
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Uscita")
				.getLabirinto();
		this.partita = new Partita(lab);

		this.comandoPrendi.setParametro("spada");
		this.comandoPrendi.esegui(this.partita);

		// Verifiche: La borsa è vuota e la stanza non è esplosa
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("spada"));
	}
}
