package test;

import java.util.Arrays;

import dao.AcquirenteImplDao;
import dao.OrdineImplDao;
import entity.Acquirente;
import entity.Ordine;
import entity.Residenza;

public class Main {

	public static void main(String[] args) {

		 AcquirenteImplDao acquirenteDao = new AcquirenteImplDao();
	     OrdineImplDao ordineDao = new OrdineImplDao();

	     Acquirente acq1 = new Acquirente("RSSMRA80A01H501U", "Raffaele", "Porcaro", 123456789, new Residenza("Via Napoli 4", "80078", "Napoli"));
	     Acquirente acq2 = new Acquirente("VRNGNN85B12F205Z", "Giuseppe", "Esposito", 987654321, new Residenza("Via Milano 10", "20100", "Milano"));
	     Acquirente acq3 = new Acquirente("BNCLDA90C03G209Y", "Carlo", "Bianchi", 555666777, new Residenza("Via Napoli 5", "80100", "Napoli"));

	     Ordine ordine1 = new Ordine("10/02/2026", 100, 2);
	     Ordine ordine2 = new Ordine("5/02/2026", 150, 3);
	     Ordine ordine3 = new Ordine("20/02/2026", 200, 5);

	     
	     ordine1.setAcquirente(acq1);
	     ordine2.setAcquirente(acq2);
	     ordine3.setAcquirente(acq3);
	     
	     acquirenteDao.insertMany(Arrays.asList(acq1, acq2, acq3));
	     ordineDao.insertMany(Arrays.asList(ordine1, ordine2, ordine3));
	     
	     
	     //Aggiornamento telefono dell'acquirente
	     System.out.println("\nAggiornamento telefono...");
	     acquirenteDao.AggiornaTelefono(acq1.getCodiceFiscale(), 111222333);
	     Acquirente acqAggiornato = acquirenteDao.findOne(acq1.getCodiceFiscale());
	     System.out.println("Acquirente aggiornato: " + acqAggiornato.getNome() + ", telefonoAggiornato: " + acqAggiornato.getTelefono());

	     //cancellazioen ordine
	     System.out.println("\nCancellazione ordine...");
	     ordineDao.delete(ordine2.getId());
	     System.out.println("Ordine con ID: " + ordine2.getId() + " è stato cancellato");	     
	
	
	     //findAll degli ordini (dopo cancellazione)
	     System.out.println("\nLista ordini:");
	     for (Ordine ordine : ordineDao.findAll()) {
	         System.out.println(ordine);
	     }
	}	
}
