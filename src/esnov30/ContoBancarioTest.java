package esnov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario contoBancario1 = new ContoBancario(); // dichiaro e creo un oggetto di tipo ContoBancario
		
		// inizializzazione campi dell'istanza
		contoBancario1.intestatario = "Mario Rossi";
		
		contoBancario1.saldo = 1000.00; // assegno il valore del saldo iniziale
		contoBancario1.saldoIniziale(); // stampo il valore del saldo iniziale
		
		contoBancario1.importo = 500.00; // assegno il valore del versamento
		contoBancario1.versamento(); // stampo il valore del saldo aggiornato dopo il versamento
		
		contoBancario1.importo = 200.00; // assegno il valore del prelievo
		contoBancario1.prelievo(); // stampo il valore del saldo riaggiornato dopo il prelievo
		
		contoBancario1.tassoInteresse = 3; // assegno il valore al tasso di interesse
		contoBancario1.mostraSaldoConInteresse(); // stampo il saldo del conto corrente aggiornato all'applicazione del tasso di interesse
	
	}

}
