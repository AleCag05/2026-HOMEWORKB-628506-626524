package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.Mago;

public class ComandoRegalaTest {

	private ComandoRegala comando;
	private Partita partita;
	private IOSimulator io;

	@BeforeEach
	public void setUp() {
		this.comando = new ComandoRegala();
		this.io = new IOSimulator();
		this.comando.setIo(this.io);
		
		Labirinto lab = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.getLabirinto();
		this.partita = new Partita(lab);
		
		// Inseriamo un mago nella stanza per fargli ricevere il regalo
		Mago mago = new Mago("Merlino", "Sono un mago", new Attrezzo("bacchetta", 1));
		this.partita.getStanzaCorrente().setPersonaggio(mago);
	}

	@Test
	public void testEseguiRegalaAttrezzoPresenteInBorsa() {
		Attrezzo osso = new Attrezzo("osso", 2);
		this.partita.getGiocatore().getBorsa().addAttrezzo(osso);
		
		this.comando.setParametro("osso");
		this.comando.esegui(this.partita);
		
		// Verifica: l'osso non è più nella borsa
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("osso"));
	}
}