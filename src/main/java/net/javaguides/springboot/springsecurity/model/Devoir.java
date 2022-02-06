package net.javaguides.springboot.springsecurity.model;


import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;


import com.fasterxml.jackson.annotation.JsonBackReference;


@Entity
public class Devoir {

	

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long idevoir;
	
	private String nomDevoir;
	private String descrition;
	
	private String dateCreation;
	private String dateLimite; 
	
	private String note; 
	
	

	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Devoir cours;



	public Long getIdevoir() {
		return idevoir;
	}



	public void setIdevoir(Long idevoir) {
		this.idevoir = idevoir;
	}



	public String getNomDevoir() {
		return nomDevoir;
	}



	public void setNomDevoir(String nomDevoir) {
		this.nomDevoir = nomDevoir;
	}



	public String getDescrition() {
		return descrition;
	}



	public void setDescrition(String descrition) {
		this.descrition = descrition;
	}



	public String getDateCreation() {
		return dateCreation;
	}



	public void setDateCreation(String dateCreation) {
		this.dateCreation = dateCreation;
	}



	public String getDateLimite() {
		return dateLimite;
	}



	public void setDateLimite(String dateLimite) {
		this.dateLimite = dateLimite;
	}



	public String getNote() {
		return note;
	}



	public void setNote(String note) {
		this.note = note;
	}



	public Devoir getCours() {
		return cours;
	}



	public void setCours(Devoir cours) {
		this.cours = cours;
	}


	
	
}
