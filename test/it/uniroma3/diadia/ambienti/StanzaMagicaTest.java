package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaMagicaTest {
private StanzaMagica stanza;
	
	@BeforeEach
	public void setUp() {
		this.stanza=new StanzaMagica("testStanzaMagica");
	}
	
	@Test 
	public void testimpostaStanzaAdiacente_nessunaDirezione() {
		assertNull(this.stanza.getStanzaAdiacente("nord"));
		assertNull(this.stanza.getStanzaAdiacente("sud"));
		assertNull(this.stanza.getStanzaAdiacente("est"));
		assertNull(this.stanza.getStanzaAdiacente("ovest"));
	}
	
	@Test 
	public void testimpostaStanzaAdiacente_unaDirezione() {
		Stanza salotto=new Stanza("Salotto");
		this.stanza.impostaStanzaAdiacente("nord", salotto);
		assertEquals(salotto, this.stanza.getStanzaAdiacente("nord"), "Non è stata ben associata la direzione e la stanza adiacente");
	}
	
	@Test
	public void testimpostaStanzaAdiacente_direzioniPresentiDiverse() {
		Stanza cucina=new Stanza("Cucina");
		Stanza salotto=new Stanza("Salotto");
		this.stanza.impostaStanzaAdiacente("nord", salotto);
		this.stanza.impostaStanzaAdiacente("sud", cucina);
		assertEquals(cucina, this.stanza.getStanzaAdiacente("sud"), "Non è stata ben associata la direzione e la stanza adiacente");
	}
	
	@Test
	public void testimpostaStanzaAdiacente_direzioniPiene() {
		Stanza s1= new Stanza("s1");
		Stanza s2= new Stanza("s2");
		Stanza s3= new Stanza("s3");
		Stanza cucina=new Stanza("Cucina");
		Stanza salotto=new Stanza("Salotto");
		this.stanza.impostaStanzaAdiacente("nord", salotto);
		this.stanza.impostaStanzaAdiacente("sud", cucina);
		this.stanza.impostaStanzaAdiacente("est", s1);
		this.stanza.impostaStanzaAdiacente("ovest", s2);
		this.stanza.impostaStanzaAdiacente("fittizia", s3); //il programma non deve inserire questa direzione
		assertNull(this.stanza.getStanzaAdiacente("fittizia"), "Deve restituire Null pochè la stanza ha già tutte le direzioni piene");
	}
	
	//da ora vediamo i test per la funzione magica
	@Test
	public void TestAddAttrezzo() {
		Attrezzo appoggio= new Attrezzo("appoggio",2);
		
		assertTrue(this.stanza.addAttrezzo(appoggio));
		assertEquals(this.stanza.getcontatoreAttrezziPosati(), 1);
		assertEquals(this.stanza.removeAttrezzo(appoggio.getNome()),appoggio);
		
	}
	
	@Test
	public void TestProvaMagia() {
		for(int i=0; i<3; i++) {
			Attrezzo appoggio= new Attrezzo("oggetto"+i, i);
			this.stanza.addAttrezzo(appoggio);
		}
		Attrezzo magico=new Attrezzo("abc",3);
		Map<String, Attrezzo> attrezzi=this.stanza.getAttrezzi();
		this.stanza.addAttrezzo(magico);
		
		assertNotNull(attrezzi.get("cba"));
		magico=attrezzi.get("cba");
		assertEquals(magico.getPeso(), 6);
	}
}
