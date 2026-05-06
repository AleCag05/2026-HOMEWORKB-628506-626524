package it.uniroma3.diadia;

import java.util.ArrayList;
import java.util.List;

public class IOSimulator implements IO {

	private String[] righeDaLeggere;
	private int indiceRigaCorrente;
	private List<String> messaggiStampati;

	public IOSimulator(String... righeDaLeggere) {
		this.righeDaLeggere = righeDaLeggere;
		this.indiceRigaCorrente = 0;
		this.messaggiStampati = new ArrayList<>();
	}

	@Override
	public String leggiRiga() {
		String riga = null;
		if (this.indiceRigaCorrente < this.righeDaLeggere.length) {
			riga = this.righeDaLeggere[this.indiceRigaCorrente];
			this.indiceRigaCorrente++;
		}
		return riga;
	}

	@Override
	public void mostraMessaggio(String messaggio) {
		this.messaggiStampati.add(messaggio);
	}

	public List<String> getMessaggiStampati() {
		return this.messaggiStampati;
	}
	
	public boolean hasMessaggio(String messaggioAtteso) {
		for (String m : this.messaggiStampati) {
			if (m != null && m.contains(messaggioAtteso)) {
				return true;
			}
		}
		return false;
	}
}