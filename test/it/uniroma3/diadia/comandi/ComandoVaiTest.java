package it.uniroma3.diadia.comandi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;

public class ComandoVaiTest {

	private Partita partita;
	private Comando comandoVai;
	private IOSimulator io;

	@Before
	public void setUp() {
		this.comandoVai = new ComandoVai();
		this.io = new IOSimulator(); 
		this.comandoVai.setIo(this.io);
	}

	@Test
	public void testVaiDirezioneInesistente_Monolocale() {
		// 1. Fixture Monolocale (nessuna via d'uscita)
		Labirinto monolocale = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Atrio")
				.getLabirinto();
		
		this.partita = new Partita(monolocale);
		
		this.comandoVai.setParametro("nord");
		this.comandoVai.esegui(this.partita);
		
		// 3. Asserzione: Il giocatore  resta nell'Atrio
		assertEquals("Atrio", this.partita.getStanzaCorrente().getNome());
	}

	@Test
	public void testVaiDirezioneEsistente_Bilocale() {
		// 1. Fixture Bilocale (Atrio collegato alla Biblioteca a nord)
		Labirinto bilocale = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Biblioteca")
				.addAdiacenza("Atrio", "Biblioteca", "nord")
				.getLabirinto();
		
		this.partita = new Partita(bilocale);

		this.comandoVai.setParametro("nord");
		this.comandoVai.esegui(this.partita);
		
		// 3. Asserzione: Il giocatore si è spostato con successo
		assertEquals("Biblioteca", this.partita.getStanzaCorrente().getNome());
	}
	
	@Test
	public void testVaiDirezioneBloccata_TrilocaleConStanzaBloccata() {
		// 1. Fixture Avanzata: Usiamo i nuovi tipi di stanza
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaBloccata("Corridoio", "nord", "chiave")
				.addAdiacenza("Atrio", "Corridoio", "est")
				.getLabirinto();
		
		this.partita = new Partita(lab);
		
		// Andiamo a est nel corridoio bloccato
		this.comandoVai.setParametro("est");
		this.comandoVai.esegui(this.partita);
		
		// Ora proviamo ad andare a nord (direzione bloccata perché non abbiamo la chiave)
		this.comandoVai.setParametro("nord");
		this.comandoVai.esegui(this.partita);
		
		// 3. Asserzione: Il giocatore è rimasto nel Corridoio
		assertEquals("Corridoio", this.partita.getStanzaCorrente().getNome());
	}
}