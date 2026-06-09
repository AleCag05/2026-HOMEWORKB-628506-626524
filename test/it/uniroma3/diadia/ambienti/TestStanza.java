package it.uniroma3.diadia.ambienti;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

import org.junit.jupiter.api.BeforeEach;

class TestStanza {
	
	private Stanza stanza;
	
	@BeforeEach
	public void setUp() {
		this.stanza=new Stanza("testStanza");
	}
	
	@Test 
	public void testimpostaStanzaAdiacente_nessunaDirezione() {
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
	
	@Test
	public void testimpostaUltimaStanzaAdiacente() {
		Stanza s1= new Stanza("s1");
		Stanza s2= new Stanza("s2");
		Stanza s3= new Stanza("s3");
		Stanza cucina=new Stanza("Cucina");
		this.stanza.impostaStanzaAdiacente("nord",s1);
		this.stanza.impostaStanzaAdiacente("sud", s2);
		this.stanza.impostaStanzaAdiacente("est", s3);
		this.stanza.impostaStanzaAdiacente("ovest", cucina);
		assertNotNull(this.stanza.getStanzaAdiacente("ovest"), "Deve restituire Null pochè la stanza ha già tutte le direzioni piene");
	}
	
	@Test
	public void hasAttrezzoTest() {
		Attrezzo attrezzo=new Attrezzo("appoggio",1);
		this.stanza.addAttrezzo(attrezzo);
		assertTrue(this.stanza.hasAttrezzo(attrezzo.getNome()));
		assertFalse(this.stanza.hasAttrezzo("falso"));
	}
	
}
