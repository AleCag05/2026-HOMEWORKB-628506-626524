package it.uniroma3.diadia.comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IOSimulator;

public class FabbricaComandiIntrospettivaTest {

	private FabbricaDiComandi fabbrica;
	private IOSimulator io;

	@BeforeEach
	public void setUp() {
		this.fabbrica = new FabbricaComandiIntrospettiva();
		this.io = new IOSimulator();
	}

	@Test
	public void testCostruisciComandoValido_ConParametro() {
		Comando comando = this.fabbrica.costruisciComando("vai nord", io);
		
		assertNotNull(comando);
		// Verifico che la reflection abbia istanziato esattamente la classe giusta
		assertEquals(ComandoVai.class, comando.getClass());
		// Verifico che il parametro sia stato estratto e assegnato correttamente
		assertEquals("nord", comando.getParametro());
	}
	
	@Test
	public void testCostruisciComandoValido_ConParametro_ConMaiuscole() {
		Comando comando = this.fabbrica.costruisciComando("vAi nORd", io);
		
		assertNotNull(comando);
		// Verifico che la reflection abbia istanziato esattamente la classe giusta
		assertEquals(ComandoVai.class, comando.getClass());
		// Verifico che il parametro sia stato estratto e assegnato correttamente
		assertEquals("nord", comando.getParametro());
	}

	@Test
	public void testCostruisciComandoValido_SenzaParametro() {
		Comando comando = this.fabbrica.costruisciComando("fine", io);
		
		assertNotNull(comando);
		assertEquals(ComandoFine.class, comando.getClass());
		assertNull(comando.getParametro(), "Il comando fine non dovrebbe avere parametri");
	}

	@Test
	public void testCostruisciComandoNonValido_NomeInesistente() {
		// "pippo" non corrisponde a nessuna classe ComandoPippo
		Comando comando = this.fabbrica.costruisciComando("pippo", io);
		
		assertNotNull(comando);
		// Deve essere catturato dal catch e restituire ComandoNonValido
		assertEquals(ComandoNonValido.class, comando.getClass());
	}

	@Test
	public void testCostruisciComando_CasoLimiteStringaVuota() {
		// L'utente preme solo il tasto invio
		Comando comando = this.fabbrica.costruisciComando("", io);
		
		assertNotNull(comando);
		assertEquals(ComandoNonValido.class, comando.getClass());
	}

	@Test
	public void testCostruisciComando_CasoLimiteSpaziVuoti() {
		// L'utente digita solo degli spazi
		Comando comando = this.fabbrica.costruisciComando("    ", io);
		
		assertNotNull(comando);
		assertEquals(ComandoNonValido.class, comando.getClass());
	}
	
	@Test
	public void testCostruisciComando_CasoLimiteStringaNull() {
		// Misura di sicurezza per prevenire crash se viene passato un null diretto
		Comando comando = this.fabbrica.costruisciComando(null, io);
		
		assertNotNull(comando);
		assertEquals(ComandoNonValido.class, comando.getClass());
	}
}
