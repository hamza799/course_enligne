package net.javaguides.springboot.springsecurity.model;


import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class actionmessage {

	
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	
	private String message ; 
	
	private String action ;
	
	private Date date ;

	private String nom ;
	
	
	

    





	public actionmessage() {
		super();
		// TODO Auto-generated constructor stub
	}









	public actionmessage(Long id, String message, String action, Date date, String nom) {
		super();
		this.id = id;
		this.message = message;
		this.action = action;
		this.date = date;
		this.nom = nom;
		
	}









	public String getNom() {
		return nom;
	}





	public void setNom(String nom) {
		this.nom = nom;
	}





	public Date getDate() {
		return date;
	}



	public void setDate(Date date) {
		this.date = date;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}









	
}




