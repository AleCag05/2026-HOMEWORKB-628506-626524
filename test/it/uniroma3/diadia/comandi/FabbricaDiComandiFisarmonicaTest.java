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
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Non Valido");
	}
	
	
	
	
	@Test
	public void TestcomandoVai_senzaDirezione() {
		this.nomeComando="vai";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Vai");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoVai_conDirezione() {
		this.nomeComando="vai nord";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Vai");
		assertEquals(this.comandoVerifica.getParametro(),"nord");
	}
	
	
	
	
	
	@Test
	public void TestcomandoPrendi_senzaParametro() {
		this.nomeComando="prendi";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Prendi");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoPrendi_conParametro() {
		this.nomeComando="prendi martello";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Prendi");
		assertEquals(this.comandoVerifica.getParametro(),"martello");
	}
	
	
	
	
	@Test
	public void TestcomandoPosa_senzaParametro() {
		this.nomeComando="posa";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Posa");
		assertNull(this.comandoVerifica.getParametro());
	}
	@Test
	public void TestcomandoPosa_conParametro() {
		this.nomeComando="posa martello";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Posa");
		assertEquals(this.comandoVerifica.getParametro(),"martello");
	}
	
	
	
	@Test
	public void TestcomandoAiuto() {
		this.nomeComando="aiuto";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Aiuto");
	}
	
	
	
	@Test
	public void TestcomandoFine() {
		this.nomeComando="fine";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Fine");
	}
	
	
	
	@Test
	public void TestcomandoGuarda() {
		this.nomeComando="guarda";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Guarda");
	}
	
	
	
	@Test
	public void TestcomandoInesistente() {
		this.nomeComando="";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Non Valido");
	}
	
	
	@Test
	public void TestcomandoMAIUSCOLO() {
		this.nomeComando="GUARDA";
		comandoVerifica= costruttore.costruisciComando(nomeComando);
		assertEquals(this.comandoVerifica.getNome(), "Comando Guarda");
	}
}
