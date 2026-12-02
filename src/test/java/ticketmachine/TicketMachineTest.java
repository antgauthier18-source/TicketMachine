package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}


	//S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
	@Test
	void montantInsereInsuffisantPasImpression(){

		machine.insertMoney(PRICE-1);
		assertFalse(machine.printTicket(), "Impression alors que lemontant est insuffisant");

	}
	@Test

	//S4
	void montantSuffisantImpression(){
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(),"pas d'impression alors que le montant est suffisant" );
	}

	//S5
	@Test
	void baisseBalanceQuandImpression(){
		machine.insertMoney(PRICE + 10);
		machine.printTicket();
		assertEquals(10, machine.getBalance(), "Le Price n'a pas été correctement déduit après impression du ticket");
	}

	//S6

	@Test
	void MontantTotalCollectMAJAvantImpression(){
		machine.insertMoney(PRICE);
		assertEquals(0, machine.getTotal(), "Le total collecté n'est pas mis à jour après l'impression");
	}

	//S7
	@Test
	void rendCorrectementMonnaie(){
		machine.insertMoney(30);
		assertEquals(30, machine.refund(), "le montant remboursé est incorrect");	
	}

	//S8
	@Test
	void refundMetBalanceAZero(){
		machine.insertMoney(20);
		machine.refund();
		assertEquals(0,machine.getBalance(), "Le balance n'est pas remise à 0 après le rendu de la monnaie");

	}

	//S9
	@Test
	void insererMontantNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-30),
				"L'insertion d'un montant négatif est possible");
	}

	//S10
	@Test
	void prixNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1),
				"Une machine avec un prix négatif ne devrait pas pouvoir être créée");
	}void delivrerTicketQuandPrixNegatif(){
		

	}




}
