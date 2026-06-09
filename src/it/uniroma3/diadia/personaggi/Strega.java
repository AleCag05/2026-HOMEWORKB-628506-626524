package it.uniroma3.diadia.personaggi;

import java.util.LinkedList;
import java.util.List;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Strega extends AbstractPersonaggio {
	private static final String MESSAGGIO_NO_SALUTO= "Prossima volta impari a salutare, maleducato";
	private static final String MESSAGGIO_SALUTATA="Quanto sei educato, guarda dove ti porto..";
	public Strega(String nome, String presentazione) {
		super(nome, presentazione);
	}

	@Override
	public String agisci(Partita partita) { // ti teletrasporta nella camera vicin con più attrezzi se all'inizio la saluti, altrimenti in quella con meno attrezzi
		Stanza teletrasporto;
		if(this.haSalutato()) {
			teletrasporto= doveTiPorto(partita);
			partita.setStanzaCorrente(teletrasporto);
			return MESSAGGIO_SALUTATA;
		} else {
			teletrasporto= doveTiPorto(partita);
			partita.setStanzaCorrente(teletrasporto);
			return MESSAGGIO_NO_SALUTO;
		}
	}
	
	private Stanza doveTiPorto(Partita partita){ //funzione che restituisce la stanza con + o - oggetti a seconda della necessità
		List<Stanza> stanzeAdiacenti= new LinkedList(partita.getStanzaCorrente().getstanzeAdiacenti().values());
		
		if(this.haSalutato()) {
			Stanza stanzaMax= stanzeAdiacenti.get(0);
			int valMax= stanzaMax.getNumeroAttrezzi();
			
			for(Stanza s:stanzeAdiacenti) {
				if(s.getNumeroAttrezzi()>valMax) {
					valMax=s.getNumeroAttrezzi();
					stanzaMax=s;
				}
			}
			return stanzaMax;
		}else {
			Stanza stanzaMin= stanzeAdiacenti.get(0);
			int valMin= stanzaMin.getNumeroAttrezzi();
			
			for(Stanza s:stanzeAdiacenti) {
				if(s.getNumeroAttrezzi()<valMin) {
					valMin=s.getNumeroAttrezzi();
					stanzaMin=s;
				}
			}
			return stanzaMin;
		}
		
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo) { //ride e si tiene l'oggetto
		return "AHAHHAHAHAHAHA";
	}
}
