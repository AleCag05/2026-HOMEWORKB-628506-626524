package it.uniroma3.diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class DiaDiaTest {

	@Test
	public void testPartitaTerminataConComandoFine() {
		//inserisce un solo comando e chiude il gioco
		IOSimulator io = new IOSimulator("fine");
		DiaDia gioco = new DiaDia(io);
		
		gioco.gioca();
		
		//Verifico che il gioco abbia elaborato la fine e stampato i saluti
		assertTrue(io.hasMessaggio("Grazie di aver giocato!"));
	}

	@Test
	public void testPartitaVintaAndandoANord() {
		//l'entrata è "Atrio", l'uscita è "Biblioteca" (a nord)
		IOSimulator io = new IOSimulator("vai nord");
		DiaDia gioco = new DiaDia(io);
		
		gioco.gioca();
		
		//Verifico che sia entrato nella stanza vincente e che il gioco sia finito
		assertTrue(io.hasMessaggio("Hai vinto")); // Oppure il messaggio che stampa per la vittoria
	}

	@Test
	public void testComandoNonValidoPoiFine() {
		//comando inesistente e poi esce
		IOSimulator io = new IOSimulator("salta", "fine");
		DiaDia gioco = new DiaDia(io);
		
		gioco.gioca();
		
		// Verifico che il gioco abbia intercettato l'errore
		assertTrue(io.hasMessaggio("Comando sconosciuto"));
		// E che si sia chiuso correttamente dopo
		assertTrue(io.hasMessaggio("Grazie di aver giocato!"));
	}
	
	@Test
	public void testEsploraEPrendiAttrezzo() {
		// All'inizio siamo nell'Atrio. C'è un "osso". Lo prendiamo e usciamo.
		IOSimulator io = new IOSimulator("prendi osso", "fine");
		DiaDia gioco = new DiaDia(io);
		
		gioco.gioca();
		
		// Verifichiamo che il gioco abbia confermato che ora l'attrezzo non è più nella stanza
		assertFalse(io.hasMessaggio("Attrezzi nella stanza: osso"));
	}
}
