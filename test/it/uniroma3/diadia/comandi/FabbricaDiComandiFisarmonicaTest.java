package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FabbricaDiComandiFisarmonicaTest {
	
	private String nomeComando;
	private Comando comandoVerifica;
	private FabbricaDiComandiFisarmonica costruttore;
	
	@BeforeEach
	public void setUp() {
		this.costruttore= new FabbricaDiComandiFisarmonica();
	}
	
	@Test
	public void TestcomandoVuoto() {
		this.nomeComando="";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoNonValido");
	}
	
	
	
	
	@Test
	public void TestcomandoVai_senzaDirezione() {
		this.nomeComando="vai";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoVai");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoVai_conDirezione() {
		this.nomeComando="vai nord";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoVai");
		assertEquals(this.comandoVerifica.getParametro(),"nord");
	}
	
	
	
	
	
	@Test
	public void TestcomandoPrendi_senzaParametro() {
		this.nomeComando="prendi";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoPrendi");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoPrendi_conParametro() {
		this.nomeComando="prendi martello";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoPrendi");
		assertEquals(this.comandoVerifica.getParametro(),"martello");
	}
	
	
	
	
	@Test
	public void TestcomandoPosa_senzaParametro() {
		this.nomeComando="posa";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoPosa");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoPosa_conParametro() {
		this.nomeComando="posa martello";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoPosa");
		assertEquals(this.comandoVerifica.getParametro(),"martello");
	}
	
	
	
	@Test
	public void TestcomandoAiuto() {
		this.nomeComando="aiuto";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoAiuto");
	}
	
	
	
	@Test
	public void TestcomandoFine() {
		this.nomeComando="fine";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoFine");
	}
	
	
	
	@Test
	public void TestcomandoGuarda() {
		this.nomeComando="guarda";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoGuarda");
	}
	
	
	
	@Test
	public void TestcomandoInesistente() {
		this.nomeComando="";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoNonValido");
	}
	
	
	@Test
	public void TestcomandoMAIUSCOLO() {
		this.nomeComando="GUARDA";
		comandoVerifica= costruttore.costruisciComando(nomeComando, null);
		assertEquals(this.comandoVerifica.getNome(), "ComandoGuarda");
	}
}
