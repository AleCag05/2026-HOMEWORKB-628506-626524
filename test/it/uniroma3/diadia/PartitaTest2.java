package it.uniroma3.diadia;

import static org.junit.Assert.*;
import org.junit.Test;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;

public class PartitaTest2 {

	@Test
	public void testPartitaVintaSubito_Monolocale() {
		// Se la stanza iniziale coincide con l'uscita, la partita è già vinta!
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Uscita")
				.addStanzaVincente("Uscita")
				.getLabirinto();
		
		Partita p = new Partita(lab);
		
		assertTrue(p.isFinita());
		assertTrue(p.vinta());
	}

	@Test
	public void testPartitaPersaPerCfuEsauriti() {
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Uscita")
				.getLabirinto();
		
		Partita p = new Partita(lab);
		
		// Portiamo manualmente i CFU a zero
		p.getGiocatore().setCfu(0);
		
		assertTrue(p.isFinita());
		assertFalse(p.vinta()); // È finita ma NON è vinta (quindi è persa)
	}

	@Test
	public void testPartitaNonFinita() {
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Uscita")
				.getLabirinto();
		
		Partita p = new Partita(lab);
		
		// Giocatore con CFU pieni e lontano dall'uscita
		assertFalse(p.isFinita());
		assertFalse(p.vinta());
	}
	
	@Test
	public void testPartitVinta() {
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Uscita").addAdiacenza("Atrio", "Uscita", "nord")
				.getLabirinto();
		
		Partita p = new Partita(lab);
		Stanza s= lab.StanzaInizioPartita();
		s=s.getStanzaAdiacente("nord");
		p.setStanzaCorrente(s);
		assertTrue(p.isFinita());
		assertTrue(p.vinta());
	}
	
}