package net.javaguides.springboot.springsecurity.web.dto;

public class EtudiantDtoTable {

	
	
	private String id;
	
	private String nom;
	
	private String prenom;
	
	private String cin;

	
	public EtudiantDtoTable() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public EtudiantDtoTable(String id, String nom, String prenom, String cin) {
		super();
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.cin = cin;
	}

	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getCin() {
		return cin;
	}

	public void setCin(String cin) {
		this.cin = cin;
	}

	
	
	
	
	
	
	
	
}