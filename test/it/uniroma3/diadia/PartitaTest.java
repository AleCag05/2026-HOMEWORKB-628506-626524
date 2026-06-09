package it.uniroma3.diadia;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

import org.junit.jupiter.api.BeforeEach;

class PartitaTest {
	Labirinto l;
	private Partita partita;
	@BeforeEach
	public void setUp() {
		l= Labirinto.newBuilder().addStanzaIniziale("inizio").addStanzaVincente("fine").addAdiacenza("inizio", "fine", "nord").getLabirinto();
		this.partita= new Partita(l);
		
	}
	
	@Test
	public void vintaTest_inizioGioco() {
		assertFalse(this.partita.vinta(), "non può essere vinta dal principio");
	}
	
	 
	@Test
	public void vintaTest_stanzaFinta() {
		this.partita.setStanzaCorrente(new Stanza("Inesistente"));
		assertFalse(this.partita.vinta(), "non può essere vinta con una stanza a caso");
	}
	
	@Test
	public void vintaTest_finePartita() {
		Stanza vincente= l.getStanzaVincente();
		this.partita.setStanzaCorrente(vincente);
		assertTrue(this.partita.vinta(), "se trovo la stanza vincente la partita è vinta");
	}
	
	@Test
	public void isFinitaTest_inizioPartita() {
		assertFalse(this.partita.isFinita(), "non può essere finita all'inizio");
	}
	
	@Test
	public void isFinitaTest_setFinita() {
		this.partita.setFinita();
		assertTrue(this.partita.isFinita(), "Se imposto la partita come finita allora deve essere finita");
	}
	
	@Test
	public void isFinitaTest_trovataStanzaVincente() {
		Stanza vincente= l.getStanzaVincente();
		this.partita.setStanzaCorrente(vincente);
		assertTrue(this.partita.isFinita(), "se ho trovato la stanza vincente la partita finisce");
	}
	
	@Test
	public void isFinitaTest_fineCfu() {
		Giocatore giocatore=partita.getGiocatore();
		giocatore.setCfu(0);
		assertTrue(this.partita.isFinita(), "se ho finito i cfu la partita è finita");
	}
}
