package net.javaguides.springboot.springsecurity.model;

import java.util.Collection;
import java.util.Set;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
public class Etudiant {

	

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long idetud;
	
	private String nom;
	private String prenon;
	
	private String age;
	private String adresse;
	
	private String tel;
	private String cin;
	

	
	    @ManyToMany
	    @JoinTable(
	      name = "cours_etudiant", 
	      joinColumns = @JoinColumn(name = "etudiant_id"), 
	      inverseJoinColumns = @JoinColumn(name = "cours_id"))
	    @JsonIgnoreProperties("listeEtudi")
	    Set<Cours> listCours;

		@ManyToOne(fetch = FetchType.LAZY)
		@JsonBackReference
		private Classe classe;

		public Etudiant() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Etudiant(Long idetud, String nom, String prenon, String age, String adresse, String tel, String cin,
				Set<Cours> listCours, Classe classe) {
			super();
			this.idetud = idetud;
			this.nom = nom;
			this.prenon = prenon;
			this.age = age;
			this.adresse = adresse;
			this.tel = tel;
			this.cin = cin;
			this.listCours = listCours;
			this.classe = classe;
		}

		public Long getIdetud() {
			return idetud;
		}

		public void setIdetud(Long idetud) {
			this.idetud = idetud;
		}

		public String getNom() {
			return nom;
		}

		public void setNom(String nom) {
			this.nom = nom;
		}

		public String getPrenon() {
			return prenon;
		}

		public void setPrenon(String prenon) {
			this.prenon = prenon;
		}

		public String getAge() {
			return age;
		}

		public void setAge(String age) {
			this.age = age;
		}

		public String getAdresse() {
			return adresse;
		}

		public void setAdresse(String adresse) {
			this.adresse = adresse;
		}

		public String getTel() {
			return tel;
		}

		public void setTel(String tel) {
			this.tel = tel;
		}

		public String getCin() {
			return cin;
		}

		public void setCin(String cin) {
			this.cin = cin;
		}

		public Set<Cours> getListCours() {
			return listCours;
		}

		public void setListCours(Set<Cours> listCours) {
			this.listCours = listCours;
		}

		public Classe getClasse() {
			return classe;
		}

		public void setClasse(Classe classe) {
			this.classe = classe;
		}

		
		
		
    
    
	
}
