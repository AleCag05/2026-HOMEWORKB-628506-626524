package it.uniroma3.diadia.ambienti;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LabirintoTest {
	private Labirinto lab=new Labirinto();
	private Stanza stanza;
	@BeforeEach
	public void setUp() {
		this.lab=new Labirinto();
	}
	
	@Test
	public void StanzaInizioPartita() {
		this.stanza= lab.StanzaInizioPartita();
		assertEquals("Atrio", stanza.getNome());
	}
	
	@Test
	public void getStanzaVincente() {
		this.stanza= lab.getStanzaVincente();
		assertEquals("Biblioteca", stanza.getNome());
	}
	
	//fai il test per tutte le aule se hanno tutto e tutte le direzioni

}
