package it.uniroma3.diadia.giocatore;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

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
		assertNotNull(this.borsa.getAttrezzo(this.attrezzo.getNome())); 
	}
	
	@Test
	public void testaddAttrezzo_stanzaConAncoraSpazio() {
		for(int i=0; i<7; i++) {
			this.borsa.addAttrezzo(new Attrezzo("Attrezzo"+i, 1));
		}
		assertTrue(this.borsa.addAttrezzo(this.attrezzo), "Non è riuscito ad aggiungere un attrezzo in una stanza che ha già qualcosa dentro");
	}
	
	@Test
	public void testaddAttrezzo_fallisceInserimentoConNull() {
		assertFalse(this.borsa.addAttrezzo(null), "non posso inserire un  oggetto NULL!!");
	}
	
	@Test
	public void testaddAttrezzo_superaPeso() {
		this.borsa.addAttrezzo(new Attrezzo("Occupa Tutto",this.borsa.getPesoMax()));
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
	
	@Test
	public void testStessoPesoNomiDiversiRimangonoDistinti() {
		Attrezzo a2= new Attrezzo("NomeDiverso", this.attrezzo.getPeso());
		this.borsa.addAttrezzo(a2);
		this.borsa.addAttrezzo(attrezzo);
		SortedSet<Attrezzo> lista= this.borsa.getSortedSetOrdinatoPerPeso();
		assertTrue(lista.contains(a2));
		assertTrue(lista.contains(attrezzo));
		assertEquals(2, lista.size());
	}
	
	@Test
    public void testGetContenutoOrdinatoPeso() {
		Attrezzo a1= new Attrezzo("a1", this.attrezzo.getPeso()+2);
		this.borsa.addAttrezzo(a1);
		this.borsa.addAttrezzo(this.attrezzo);
		List<Attrezzo> lista= this.borsa.getContenutoOrdinatoPeso();
		
		assertEquals(this.attrezzo, lista.get(0));
		assertEquals(a1, lista.get(1));
	}
	
	@Test
    public void testGetContenutoOrdinatoPerNome() {
		Attrezzo a= new Attrezzo("a", 1);
		Attrezzo b= new Attrezzo("b",4);
		Attrezzo t= new Attrezzo("t",1);
		
		this.borsa.addAttrezzo(this.attrezzo);
		this.borsa.addAttrezzo(a);
		this.borsa.addAttrezzo(t);
		this.borsa.addAttrezzo(b); //ho fatto un inserimento random così che nonnpossono esseree ordinati per inserimento
		
		SortedSet<Attrezzo> lista= this.borsa.getContenutoOrdinatoPerNome();
		Iterator<Attrezzo> it = lista.iterator();
		
		assertEquals(it.next(), a);
		assertEquals(it.next(), b);
		assertEquals(it.next(), t);
		assertEquals(it.next(), this.attrezzo);
	}
	
	@Test
	public void testGetContenutoRaggruppatoPerPeso() {
		// Creiamo attrezzi per formare due gruppi di peso: 1 e 5.
		Attrezzo a1 = new Attrezzo("a1", 1); 
		Attrezzo b = new Attrezzo("b", 5);
		Attrezzo c = new Attrezzo("c", 1);
		
		// Inserimento sparso
		this.borsa.addAttrezzo(b);
		this.borsa.addAttrezzo(this.attrezzo);
		this.borsa.addAttrezzo(c);
		this.borsa.addAttrezzo(a1); 
		
		Map<Integer, Set<Attrezzo>> mappa = this.borsa.getContenutoRaggruppatoPerPeso();
		
		// Verifichiamo che ci sono solo 2 gruppi
		assertEquals(2, mappa.size(), "Ci devono essere due gruppi di peso");
		
		//verifico il gruppo 1
		Set<Attrezzo> peso1 = mappa.get(1);
		assertEquals(3, peso1.size());
		assertTrue(peso1.contains(this.attrezzo));
		assertTrue(peso1.contains(a1));
		assertTrue(peso1.contains(c));
		
		// Verifico il gruppo 2
		Set<Attrezzo> peso5 = mappa.get(5);
		assertEquals(1, peso5.size());
		assertTrue(peso5.contains(b));
	}

	@Test
	public void testGetSortedSetOrdinatoPerPeso() {
		Attrezzo b = new Attrezzo("b", 1); 
		Attrezzo a = new Attrezzo("a", 5);
		Attrezzo c = new Attrezzo("c", 2);
		
		
		this.borsa.addAttrezzo(c);
		this.borsa.addAttrezzo(this.attrezzo);
		this.borsa.addAttrezzo(a);
		this.borsa.addAttrezzo(b); 
		
		SortedSet<Attrezzo> lista = this.borsa.getSortedSetOrdinatoPerPeso();
		Iterator<Attrezzo> it = lista.iterator();
		
		// Verifichiamo l'ordine: b, testAttrezzo, c, a
		assertEquals(b, it.next());
		assertEquals(this.attrezzo, it.next());
		assertEquals(c, it.next());
		assertEquals(a, it.next());
	}
}
