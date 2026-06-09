package it.uniroma3.diadia;

import java.util.Scanner;

import it.uniroma3.diadia.ambienti.CaricatoreLabirinto;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.comandi.Comando;
import it.uniroma3.diadia.comandi.FabbricaComandiIntrospettiva;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il metodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 * (da un'idea di Michael Kolling and David J. Barnes) 
 * * @version base
 */
public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	
	private Partita partita;
	private IO console; 
	private Labirinto labirinto;
    
    public DiaDia(Labirinto l, IO io) {
        this.partita = new Partita(l);
        this.console = io;
        this.labirinto=l;
    }

	public void gioca() {
		String istruzione; 
		Comando comando;
		FabbricaComandiIntrospettiva comandoFornito= new FabbricaComandiIntrospettiva();
		this.console.mostraMessaggio(MESSAGGIO_BENVENUTO);
		do {		
			istruzione = this.console.leggiRiga();
			comando= comandoFornito.costruisciComando(istruzione, this.console);
			comando.esegui(partita);
		}while (!this.partita.isFinita());
		
		if (this.partita.vinta()) {
	        this.console.mostraMessaggio("Hai vinto");
	    } //se vinci fai sapere al utente che ha vinto
		
		this.console.mostraMessaggio("Grazie di aver giocato!");
	}   

	public static void main(String[] argc) {
		
		try (Scanner scannerDiLinee = new Scanner(System.in)){
			IO io = new IOConsole(scannerDiLinee);
			CaricatoreLabirinto caricatore = new CaricatoreLabirinto("labirinto1.txt");
			
			caricatore.carica();
			
			Labirinto labirinto = caricatore.getLabirinto();
			
			DiaDia gioco = new DiaDia(labirinto, io);
			gioco.gioca();
			
		} catch (Exception e) {
			// Se il file non viene trovato o è scritto male, stampiamo l'errore senza far crashare tutto
			System.err.println("Errore durante l'avvio del gioco. (IO o file non trovato)");
			e.printStackTrace();
		}
	}
}