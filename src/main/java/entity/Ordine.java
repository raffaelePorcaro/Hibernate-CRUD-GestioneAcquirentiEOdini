package entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;



@Entity
public class Ordine {

	@Id
	@Column(name = "id_ordine")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String DataRichiesta;
	private int prezzoTotale;
	private int numeroArticoli;

	
	@ManyToOne
	@JoinColumn(name = "id_acquirente")
	private Acquirente acquirente;
	
	
	
	public Ordine() {
		
	}
	
	
	
	public Ordine(int id, String dataRichiesta, int prezzoTotale, int numeroArticoli) {
		this.id = id;
		this.DataRichiesta = dataRichiesta;
		this.prezzoTotale = prezzoTotale;
		this.numeroArticoli = numeroArticoli;
	}
	
	

	public Ordine(String dataRichiesta, int prezzoTotale, int numeroArticoli) {
		this.DataRichiesta = dataRichiesta;
		this.prezzoTotale = prezzoTotale;
		this.numeroArticoli = numeroArticoli;
	}

	

	public int getId() {
		return id;
	}
	
	
	public void setId(int id) {
		this.id = id;
	}



	public String getDataRichiesta() {
		return DataRichiesta;
	}


	public void setDataRichiesta(String dataRichiesta) {
		DataRichiesta = dataRichiesta;
	}



	public int getPrezzoTotale() {
		return prezzoTotale;
	}


	public void setPrezzoTotale(int prezzoTotale) {
		this.prezzoTotale = prezzoTotale;
	}


	public int getNumeroArticoli() {
		return numeroArticoli;
	}


	public void setNumeroArticoli(int numeroArticoli) {
		this.numeroArticoli = numeroArticoli;
	}
	
	



	public Acquirente getAcquirente() {
		return acquirente;
	}



	public void setAcquirente(Acquirente acquirente) {
		this.acquirente = acquirente;
	}



	@Override
	public String toString() {
		return "Ordine [id=" + id + ", DataRichiesta=" + DataRichiesta + ", prezzoTotale=" + prezzoTotale
				+ ", numeroArticoli=" + numeroArticoli + "]";
	}
	
}
