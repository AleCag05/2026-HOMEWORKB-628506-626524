package it.uniroma3.diadia.ambienti;

import java.io.InputStream;
import java.io.StringReader;
import java.util.Scanner;

/*
 * Stanze: Atrio normale, N11 magica 3, Cantina buia lanterna, Bagno bloccata nord chiave
 * Inizio: Atrio
 * Vincente: N11
 * Attrezzi: spada 5 Atrio
 * Uscite: Atrio nord N11, Atrio sud Cantina
 * Personaggi: mago Merlino bacchetta 3 Atrio, cane Fido croccantini osso 2 Cantina, strega Amelia N11
 */

//FormatoCane: cane nome cibo nomePremio pesoPremio stanza
// FormatoMago: mago nome nomeDono pesoDono stanza
// Formato: strega nome stanza


public class CaricatoreLabirinto {

	private static final String STANZE_MARKER = "Stanze:"; 
	private static final String INIZIO_MARKER = "Inizio:";
	private static final String VINCENTE_MARKER = "Vincente:";
	private static final String ATTREZZI_MARKER = "Attrezzi:";
	private static final String USCITE_MARKER = "Uscite:";
	private static final String PERSONAGGI_MARKER = "Personaggi:";

	private Scanner scanner;
	private Labirinto.LabirintoBuilder builder;
	private Labirinto labirinto;

	public CaricatoreLabirinto(String nomeFile) {
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(nomeFile);
		if (is != null) {
			this.scanner = new Scanner(is);
		} else {
			System.out.println("Errore: File " + nomeFile + " non trovato!");
		}
		this.builder = Labirinto.newBuilder();
	}

	public CaricatoreLabirinto(StringReader reader) {
		this.scanner = new Scanner(reader);
		this.builder = Labirinto.newBuilder();
	}

	public void carica() {
		try {
			this.leggiStanze();
			this.leggiInizio();
			this.leggiVincente();
			this.leggiAttrezzi();
			this.leggiUscite();
			this.leggiPersonaggi(); // <-- AGGIUNTO!
			
			this.labirinto = this.builder.getLabirinto();
		} finally {
			if (this.scanner != null) {
				this.scanner.close();
			}
		}
	}

	private String leggiRigaCheIniziaPer(String marker) {
		while (this.scanner.hasNextLine()) {
			String riga = this.scanner.nextLine().trim();
			if (riga.startsWith(marker)) {
				return riga.substring(marker.length()).trim();
			}
		}
		return null;
	}

	private void leggiStanze() {
		String nomi = this.leggiRigaCheIniziaPer(STANZE_MARKER);
		if (nomi != null && !nomi.isEmpty()) {
			for (String specifica : nomi.split(",")) {
				String[] parti = specifica.trim().split("\\s+");
				String nomeStanza = parti[0];
				
				// Se c'è un secondo parametro è il tipo, altrimenti è una stanza "normale"
				String tipo = parti.length > 1 ? parti[1].toLowerCase() : "normale";

				switch (tipo) {
				case "magica":
					int soglia = Integer.parseInt(parti[2]);
					this.builder.addStanzaMagica(nomeStanza, soglia);
					break;
				case "buia":
					String attrezzoLuce = parti[2];
					this.builder.addStanzaBuia(nomeStanza, attrezzoLuce);
					break;
				case "bloccata":
					String direzioneBloccata = parti[2];
					String chiave = parti[3];
					this.builder.addStanzaBloccata(nomeStanza, direzioneBloccata, chiave);
					break;
				default:
					this.builder.addStanza(nomeStanza);
					break;
				}
			}
		}
	}

	private void leggiInizio() {
		String nome = this.leggiRigaCheIniziaPer(INIZIO_MARKER);
		if (nome != null && !nome.isEmpty()) {
			this.builder.addStanzaIniziale(nome.trim());
		}
	}

	private void leggiVincente() {
		String nome = this.leggiRigaCheIniziaPer(VINCENTE_MARKER);
		if (nome != null && !nome.isEmpty()) {
			this.builder.addStanzaVincente(nome.trim());
		}
	}

	private void leggiAttrezzi() {
		String stringaAttrezzi = this.leggiRigaCheIniziaPer(ATTREZZI_MARKER);
		if (stringaAttrezzi != null && !stringaAttrezzi.isEmpty()) {
			for (String specifica : stringaAttrezzi.split(",")) {
				String[] parti = specifica.trim().split("\\s+");
				if (parti.length == 3) {
					String nomeAttrezzo = parti[0];
					int peso = Integer.parseInt(parti[1]);
					String nomeStanza = parti[2];
					this.builder.addAttrezzo(nomeStanza, nomeAttrezzo, peso);
				}
			}
		}
	}

	private void leggiUscite() {
		String stringaUscite = this.leggiRigaCheIniziaPer(USCITE_MARKER);
		if (stringaUscite != null && !stringaUscite.isEmpty()) {
			for (String specifica : stringaUscite.split(",")) {
				String[] parti = specifica.trim().split("\\s+");
				if (parti.length == 3) {
					String stanzaPartenza = parti[0];
					String direzione = parti[1];
					String stanzaArrivo = parti[2];
					this.builder.addAdiacenza(stanzaPartenza, stanzaArrivo, direzione);
				}
			}
		}
	}

	private void leggiPersonaggi() {
		String stringaPersonaggi = this.leggiRigaCheIniziaPer(PERSONAGGI_MARKER);
		if (stringaPersonaggi != null && !stringaPersonaggi.isEmpty()) {
			for (String specifica : stringaPersonaggi.split(",")) {
				String[] parti = specifica.trim().split("\\s+");
				String tipo = parti[0].toLowerCase();
				String nomePersonaggio = parti[1];

				switch (tipo) {
				case "cane":
					// Formato: cane nome cibo nomePremio pesoPremio stanza
					String cibo = parti[2];
					String nomePremio = parti[3];
					int pesoPremio = Integer.parseInt(parti[4]);
					String stanzaCane = parti[5];
					this.builder.addCane(stanzaCane, nomePersonaggio, cibo, nomePremio, pesoPremio);
					break;
				case "mago":
					// Formato: mago nome nomeDono pesoDono stanza
					String nomeDono = parti[2];
					int pesoDono = Integer.parseInt(parti[3]);
					String stanzaMago = parti[4];
					this.builder.addMago(stanzaMago, nomePersonaggio, nomeDono, pesoDono);
					break;
				case "strega":
					// Formato: strega nome stanza
					String stanzaStrega = parti[2];
					this.builder.addStrega(stanzaStrega, nomePersonaggio);
					break;
				}
			}
		}
	}

	public Stanza StanzaInizioPartita() {
		return this.labirinto.StanzaInizioPartita();
	}

	public Stanza getStanzaVincente() {
		return this.labirinto.getStanzaVincente();
	}
	
	public Labirinto getLabirinto() {
		return this.labirinto;
	}
}