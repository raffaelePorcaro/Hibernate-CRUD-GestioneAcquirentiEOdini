package entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Acquirente {

	@Id
	@Column(name = "id_acquirente")
	private String codiceFiscale;
	private String nome;
	private String cognome;
	private int telefono;
	
	@Embedded
	private Residenza residenza;

	
	@OneToMany(mappedBy = "acquirente", cascade = CascadeType.ALL)
	private List<Ordine> ordini;
	
	

	public Acquirente() {
		ordini = new ArrayList<Ordine>();
	}
	


	public Acquirente(String codiceFiscale, String nome, String cognome, int telefono, Residenza residenza) {
		this.codiceFiscale = codiceFiscale;
		this.nome = nome;
		this.cognome = cognome;
		this.telefono = telefono;
		this.residenza = residenza;
		ordini = new ArrayList<Ordine>();
	}



	public String getCodiceFiscale() {
		return codiceFiscale;
	}



	public void setCodiceFiscale(String codiceFiscale) {
		this.codiceFiscale = codiceFiscale;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public String getCognome() {
		return cognome;
	}



	public void setCognome(String cognome) {
		this.cognome = cognome;
	}



	public int getTelefono() {
		return telefono;
	}



	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}



	public Residenza getResidenza() {
		return residenza;
	}



	public void setResidenza(Residenza residenza) {
		this.residenza = residenza;
	}

}
	
	
