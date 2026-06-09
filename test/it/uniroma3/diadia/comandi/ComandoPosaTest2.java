package it.uniroma3.diadia.comandi;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPosaTest2 {

	private Partita partita;
	private Comando comandoPosa;
	private IOSimulator io;

	@BeforeEach
	public void setUp() {
		this.comandoPosa = new ComandoPosa();
		this.io = new IOSimulator();
		this.comandoPosa.setIo(this.io);
		
		// Fixture base: Un labirinto vuoto
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Uscita")
				.getLabirinto();
		this.partita = new Partita(lab);
	}

	@Test
	public void testPosaAttrezzoPresenteInBorsa() {
		// Mettiamo un attrezzo nella borsa del giocatore PRIMA di eseguire il comando
		Attrezzo lanterna = new Attrezzo("lanterna", 3);
		this.partita.getGiocatore().getBorsa().addAttrezzo(lanterna);

		this.comandoPosa.setParametro("lanterna");
		this.comandoPosa.esegui(this.partita);

		// Verifiche: La lanterna NON è più in borsa, ma è apparsa sul pavimento della stanza
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("lanterna"));
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("lanterna"));
	}

	@Test
	public void testPosaAttrezzoNonPresenteInBorsa() {
		// Proviamo a posare qualcosa che non abbiamo
		this.comandoPosa.setParametro("spada");
		this.comandoPosa.esegui(this.partita);

		// Verifiche: La stanza non deve aver materializzato una spada dal nulla
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("spada"));
	}
}