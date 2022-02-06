package net.javaguides.springboot.springsecurity.web.dto;


import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class ActionMsgModel {


	private String message ; 
	
	private String action ;
	
	private Date date ; 

	
	private String nom ; 
	
	public ActionMsgModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	

	




	public ActionMsgModel(String message, String action, Date date, String nom) {
		super();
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

	@Override
	public String toString() {
		return "ActionMessage [  message=" + message + ", action=" + action + "]";
	}
	
	
}




