package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;

class ComandoAiutoTest {
	private ComandoAiuto cmd;
	private Partita partita;
	private IOSimulator io;
	
	@BeforeEach
	public void setUp() {
		this.cmd= new ComandoAiuto();
		this.io = new IOSimulator();
		this.cmd.setIo(this.io); //fondamentale per controllare il messaggio in uscita
		Labirinto.LabirintoBuilder labBuild= Labirinto.newBuilder();
		Labirinto lab= labBuild.addStanzaIniziale("ingresso").getLabirinto(); //mi serve come parametro per partita
		this.partita= new Partita(lab);
	}
	
	@Test
	void testAiuto() {
		this.cmd.esegui(this.partita);
		
		// 3. Verifichiamo che l'output contenga le parole chiave che ci aspettiamo
		assertTrue(this.io.hasMessaggio("vai"), "Manca il comando 'vai'");
		assertTrue(this.io.hasMessaggio("aiuto"), "Manca il comando 'aiuto'");
		assertTrue(this.io.hasMessaggio("fine"), "Manca il comando 'fine'");
		assertTrue(this.io.hasMessaggio("prendi"), "Manca il comando 'prendi'");
		assertTrue(this.io.hasMessaggio("posa"), "Manca il comando 'posa'");
	}

}
