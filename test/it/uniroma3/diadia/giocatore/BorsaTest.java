package it.uniroma3.diadia.giocatore;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class BorsaTest {

	private Borsa borsa;
	private Attrezzo attrezzo;
	
	@BeforeEach
	public void setUp() {
		this.borsa=new Borsa();
		this.attrezzo=new Attrezzo("testAttrezzo", 1);
	}

	@Test
	public void testaddAttrezzo_stanzavuota() {
		assertTrue(this.borsa.addAttrezzo(this.attrezzo), "Non è riuscito ad inserire l'attrezzo nella stanza vuota");
	}
	
	@Test
	public void testaddAttrezzo_VerificaAggiuntaStanzaVuota() {
		this.borsa.addAttrezzo(this.attrezzo);
		assertNotNull(this.borsa.getAttrezzi()[0]); 
	}
	
	@Test
	public void testaddAttrezzo_stanzaConAncoraSpazio() {
		for(int i=0; i<7; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		assertTrue(this.borsa.addAttrezzo(this.attrezzo), "Non è riuscito ad aggiungere un attrezzo in una stanza che ha già qualcosa dentro");
	}
	
	@Test
	public void testaddAttrezzo_stanzaPiena_fallisceInserimento() {
		for(int i=0; i<10; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		assertFalse(this.borsa.addAttrezzo(this.attrezzo)," la stanza è piena ma comunque inserisce");
	}
	
	@Test
	public void testaddAttrezzo_fallisceInserimentoConNull() {
		assertFalse(this.borsa.addAttrezzo(null), "non posso inserire un  oggetto NULL!!");
	}
	
	@Test
	public void testaddAttrezzo_superaPeso() {
		this.borsa.addAttrezzo(new Attrezzo("Occupa Tutto",10));
		assertFalse(this.borsa.addAttrezzo(this.attrezzo));
	}
	
	@Test
	public void testhasAttrezzo_nessunAttrezzo() {
		assertFalse(this.borsa.hasAttrezzo(" "), "ha trovato un oggetto quando in realtà non sono presenti");
	}
	
	@Test
	public void testhasAttrezzo_AttrezzoNonPresente() {
		this.borsa.addAttrezzo(this.attrezzo);
		assertFalse(this.borsa.hasAttrezzo(this.attrezzo.getNome()+1), "ha trovato un oggetto che non esiste/non presente nella stanza");
	}
	
	@Test
	public void testhasAttrezzo_AttrezzoPresente() {
		this.borsa.addAttrezzo(this.attrezzo);
		assertTrue(this.borsa.hasAttrezzo(this.attrezzo.getNome()),"Non ha trovato un oggetto presente nella stanza");
	}
	
	@Test
	public void testhasAttrezzo_AttrezzoPresenteUltimaPosiz() {
		for(int i=0; i<9; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		this.borsa.addAttrezzo(this.attrezzo);
		assertTrue(this.borsa.hasAttrezzo(this.attrezzo.getNome()), "non trova l'oggetto presente all'ultima posizione");
	}
	
	@Test
	public void testhasAttrezzo_AttrezzoPresenteNelMezzo() {
		for(int i=0; i<5; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		this.borsa.addAttrezzo(this.attrezzo);
		for(int i=6; i<10; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		assertTrue(this.borsa.hasAttrezzo(this.attrezzo.getNome()), "non trova l'oggetto nel mezzo");
	}
	
	@Test
	public void removeAttrezzo_nonCiSonoAttrezzi() {
		assertNull(this.borsa.removeAttrezzo("falso"), "non può eliminare oggetti da una borsa vuota");
	}
	
	@Test
	public void removeAttrezzo_rimuovoNull() {
		assertNull(this.borsa.removeAttrezzo(null), "non si può eliminare un null");
	}
	
	@Test
	public void removeAttrezzo_ceUnSoloAttrezzo() {
		this.borsa.addAttrezzo(attrezzo);
		assertEquals(this.attrezzo, this.borsa.removeAttrezzo(attrezzo.getNome()));
	}
	
	@Test
	public void removeAttrezzo_NelMezzo() {
		for(int i=0; i<10; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		assertNotNull(this.borsa.removeAttrezzo("Attrezzo5"), "non può eliminare oggetti da una borsa vuota");
		assertFalse(this.borsa.hasAttrezzo("Attrezzo5"), "l'attrezzo eliminato non deve più essere presente");
	}
	
}
