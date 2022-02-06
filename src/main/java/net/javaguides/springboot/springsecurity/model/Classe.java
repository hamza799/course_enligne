package net.javaguides.springboot.springsecurity.model;

import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Classe {


	
	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
		private Long idclasse;
		
	    private String nomClasse;
	    
	    
		@ManyToOne(fetch = FetchType.LAZY)
		@JsonBackReference
	    private Cours cours;
	
		
	    @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "classe")
	    @JsonManagedReference
	     private Collection<Etudiant> etudiant;


		public Long getIdclasse() {
			return idclasse;
		}


		public void setIdclasse(Long idclasse) {
			this.idclasse = idclasse;
		}


		public String getNomClasse() {
			return nomClasse;
		}


		public void setNomClasse(String nomClasse) {
			this.nomClasse = nomClasse;
		}


		public Cours getCours() {
			return cours;
		}


		public void setCours(Cours cours) {
			this.cours = cours;
		}


		public Collection<Etudiant> getEtudiant() {
			return etudiant;
		}


		public void setEtudiant(Collection<Etudiant> etudiant) {
			this.etudiant = etudiant;
		}



		
		
		
}
