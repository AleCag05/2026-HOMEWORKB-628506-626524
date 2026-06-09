package it.uniroma3.diadia.comandi;

import java.util.Scanner;

import it.uniroma3.diadia.IO;

public class FabbricaComandiIntrospettiva implements FabbricaDiComandi{

	@Override
	public Comando costruisciComando(String istruzione, IO console) {
		if (istruzione == null) return new ComandoNonValido(); //se ricevo una stringa null
		Scanner scannerDiParole = new Scanner(istruzione); // es. ‘vai sud’
		String nomeComando = null; // es. ‘vai’
		String parametro = null; // es. ‘sud’
		Comando comando = null;
		if (scannerDiParole.hasNext()) {
			nomeComando = scannerDiParole.next(); // prima parola: nome del comando
			nomeComando= nomeComando.toLowerCase();
		}
		if (scannerDiParole.hasNext()) {
			parametro = scannerDiParole.next(); // seconda parola: eventuale parametro
			parametro = parametro.toLowerCase();
		}
		
		if (nomeComando == null) return new ComandoNonValido(); //se non dovesse esserci niente dentro
		
		StringBuilder nomeClasse = new StringBuilder("it.uniroma3.diadia.comandi.Comando");
		nomeClasse.append(Character.toUpperCase(nomeComando.charAt(0)));
		// es. nomeClasse: ‘it.uniroma3.diadia.comandi.ComandoV’
		nomeClasse.append(nomeComando.substring(1));
		// es. nomeClasse: ‘it.uniroma3.diadia.comandi.ComandoVai’
		try {
			comando = (Comando) Class.forName(nomeClasse.toString()).newInstance();
		} catch (Exception e) {
			comando = new ComandoNonValido();
		}
		comando.setParametro(parametro);
		comando.setIo(console);
		return comando;
	}

}
