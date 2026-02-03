package entity;

import javax.persistence.Embeddable;

@Embeddable
public class Residenza {

	
 private String indirizzo;
 private String cap;
 private String citta;


 public Residenza() {}
 
 
 public Residenza(String indirizzo, String cap, String citta) {
	this.indirizzo = indirizzo;
	this.cap = cap;
	this.citta = citta;
 }

 
 public String getIndirizzo() {
	return indirizzo;
 }
 

 public void setIndirizzo(String indirizzo) {
	this.indirizzo = indirizzo;
 }
 

 public String getCap() {
	return cap;
 }

 
 public void setCap(String cap) {
	this.cap = cap;
 }

 
 public String getCitta() {
	return citta;
 }

 
 public void setCitta(String citta) {
	this.citta = citta;
 }

 
 @Override
 public String toString() {
	return "Residenza [indirizzo=" + indirizzo + ", cap=" + cap + ", citta=" + citta + "]";
	}
}
