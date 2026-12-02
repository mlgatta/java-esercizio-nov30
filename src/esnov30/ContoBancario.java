package esnov30;
 
public class ContoBancario {
	
	String intestatario; // variabile tipo string perché è un testo
	public double saldo; // variabile numerica decimale, tipo pertinente double
	public double importo; // variabile numerica decimale, tipo pertinente double
	public int tassoInteresse;// variabile numerica intera, tipo pertinente int
	public double interessi; // variabile numerica decimale, tipo pertinente double 
	
	
	public void saldoIniziale() {
		System.out.println("Nome intestatario conto corrente: " + intestatario); // stampo il nome dell'intestatario
		System.out.println("Saldo iniziale: " + saldo + "€"); // stampo il valore del suo saldo iniziale
		
	}
	
	
	public void versamento() { 
		saldo = saldo + importo; // aggiungo il valore del versamento al conto corrente
		System.out.println("Versamento: " + importo + "€"); // stampo il valore del versamento
		System.out.println("Saldo aggiornato: " + saldo + "€"); // stampo il valore del saldo aggiornato dopo il versamento
		
	}
	
	public void prelievo() {
		saldo = saldo - importo; // sottraggo il valore del prelievo al conto corrente
		System.out.println("Prelievo: " + importo + "€"); // stampo il valore del prelievo
		System.out.println("Saldo aggiornato: " + saldo + "€"); // stampo il valore del saldo aggiornato dopo il prelievo
		
	}
	
	
	public void mostraSaldoConInteresse() {
		interessi = saldo * tassoInteresse / 100; // calcolo gli interessi
		saldo = saldo + interessi; // aggiungo gli interessi al conto corrente
		System.out.println("Saldo con interesse del " + tassoInteresse + "%: " + saldo + "€"); // stampo il saldo del conto corrente aggiornato all'applicazione del tasso di interesse
		
	}
}
