package it.uniroma3.diadia.giocatore;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GiocatoreTest {
	private Giocatore giocatore;
	@BeforeEach
	public void setUp() {
		giocatore=new Giocatore();
	}
	
	@Test
	public void getCfuTest_inizioPartita() {
		assertEquals(20,this.giocatore.getCfu());
	}
	
	@Test
	public void setCfuTest() {
		giocatore.setCfu(6);
		assertEquals(6,this.giocatore.getCfu());
	}
}
