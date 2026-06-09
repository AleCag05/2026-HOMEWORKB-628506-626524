package it.uniroma3.diadia.giocatore;
import java.util.List;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import it.uniroma3.diadia.Configurazione;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Borsa {
	private int defaultPesoMax = Configurazione.getPesoMaxBorsa();
	private Map<String, Attrezzo> attrezzi;
	private int pesoMax;
	
	public Borsa() {
		this.pesoMax=defaultPesoMax;
		this.attrezzi = new HashMap<>();
	}
	
	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new HashMap<>();
	}
	
	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (attrezzo==null || this.getPeso() + attrezzo.getPeso() > this.getPesoMax())
			return false;
		this.attrezzi.put(attrezzo.getNome(), attrezzo);
		return true;
	}
	
	public int getPesoMax() {
		return pesoMax;
	}
	
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}
	
	public Map<String,Attrezzo> getAttrezzi() {
        return this.attrezzi;
    }

	
	public int getPeso() {
		int peso = 0;

		for(Attrezzo a: this.attrezzi.values()) {
			peso+=a.getPeso();
		}

		return peso;
	}
	
	public boolean isEmpty() {
		return this.attrezzi.isEmpty();
	}
	
	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.getAttrezzo(nomeAttrezzo)!=null;
	}
	
	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
		 return this.attrezzi.remove(nomeAttrezzo);
	}
	
	public String toString() {
		StringBuilder s = new StringBuilder();
		if (!this.isEmpty()) {
			s.append("Contenuto borsa ("+this.getPeso()+"kg/"+this.getPesoMax()+"kg): ");
			for (Attrezzo a: this.attrezzi.values())
				s.append(a.toString()+" ");
		}
		else
			s.append("Borsa vuota");
		return s.toString();
	}
	
	public List<Attrezzo> getContenutoOrdinatoPeso(){
		List<Attrezzo> listaOrdinata= new LinkedList<>(this.attrezzi.values());
		listaOrdinata.sort(new Comparator<Attrezzo>(){
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				return a1.getPeso()-a2.getPeso();
			}
		});
		return listaOrdinata;
	}

	
	public SortedSet<Attrezzo> getContenutoOrdinatoPerNome() {
	    SortedSet<Attrezzo> listaOrdinata = new TreeSet<>(new Comparator<Attrezzo>() {
	        @Override
	        public int compare(Attrezzo a1, Attrezzo a2) {
	            return a1.getNome().compareTo(a2.getNome());
	        }
	    });
	    
	    // Aggiungi tutti gli attrezzi che hai nella mappa attuale dentro al TreeSet
	    listaOrdinata.addAll(this.attrezzi.values());
	    
	    return listaOrdinata;
	}
	
	public Map<Integer,Set<Attrezzo>> getContenutoRaggruppatoPerPeso(){
		Map<Integer,Set<Attrezzo>> nuovaMappa= new HashMap<>();
		
		for(Attrezzo a: this.attrezzi.values()) {
			if(!nuovaMappa.containsKey(a.getPeso())) {
				Set<Attrezzo> lista= new HashSet<>();
				nuovaMappa.put(a.getPeso(), lista);
			}
			nuovaMappa.get(a.getPeso()).add(a);
		}
		return nuovaMappa;
	}
	
	public SortedSet<Attrezzo> getSortedSetOrdinatoPerPeso() {
	    SortedSet<Attrezzo> ordinato = new TreeSet<>(new Comparator<Attrezzo>() {
	        @Override
	        public int compare(Attrezzo a1, Attrezzo a2) {
	            int differenzaPeso = a1.getPeso() - a2.getPeso();
	            // 2. Se il peso è diverso, ordiniamo in base a quello
	            if (differenzaPeso != 0) {
	                return differenzaPeso;
	            }
	            // 3. Se il peso è IDENTICO, ordiniamo per nome
	            return a1.getNome().compareTo(a2.getNome());
	        }
	    });

	    ordinato.addAll(this.attrezzi.values());
	    
	    return ordinato;
	}
}