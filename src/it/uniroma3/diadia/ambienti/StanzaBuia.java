package it.uniroma3.diadia.ambienti;

public class StanzaBuia extends Stanza{
	
	private String attrezzoChiave;
	
	public StanzaBuia(String nome, String attrezzo) {
		super(nome);
		this.attrezzoChiave=attrezzo;
	}
	
	@Override
	public String getDescrizione() {
		if(this.hasAttrezzo(attrezzoChiave)) {
			return this.toString();
		}else {
			return "qui c'è buio pesto";
		}
    }
}
