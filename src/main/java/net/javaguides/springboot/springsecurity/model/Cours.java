package net.javaguides.springboot.springsecurity.model;

import java.util.Collection;
import java.util.Set;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
public class Cours {

	
	
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long idcours;
	

	private String dateCreation; 
	
	private String descriptionCours;
	
	private String name;
	private String code;
	
	
	private String matiere;
	


	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Enseignant enseignant;
	
	
	 @ManyToMany(mappedBy = "listCours")
	 @JsonIgnoreProperties("listCours")
	 Set<Etudiant> listeEtudi;

	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "cours")
	 @JsonManagedReference
	 private Collection<Devoir> devoir;
	 
	 
	 
	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "cours")
	 @JsonManagedReference
	 private Collection<Message> message;

	 

	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "cours")
	 @JsonManagedReference
	 private Collection<Classe> classe;



	public Long getIdcours() {
		return idcours;
	}



	public void setIdcours(Long idcours) {
		this.idcours = idcours;
	}



	public String getDateCreation() {
		return dateCreation;
	}



	public void setDateCreation(String dateCreation) {
		this.dateCreation = dateCreation;
	}



	public String getDescriptionCours() {
		return descriptionCours;
	}



	public void setDescriptionCours(String descriptionCours) {
		this.descriptionCours = descriptionCours;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getCode() {
		return code;
	}



	public void setCode(String code) {
		this.code = code;
	}



	public String getMatiere() {
		return matiere;
	}



	public void setMatiere(String matiere) {
		this.matiere = matiere;
	}



	public Enseignant getEnseignant() {
		return enseignant;
	}



	public void setEnseignant(Enseignant enseignant) {
		this.enseignant = enseignant;
	}



	public Collection<Devoir> getDevoir() {
		return devoir;
	}



	public void setDevoir(Collection<Devoir> devoir) {
		this.devoir = devoir;
	}



	public Collection<Message> getMessage() {
		return message;
	}



	public void setMessage(Collection<Message> message) {
		this.message = message;
	}



	public Collection<Classe> getClasse() {
		return classe;
	}



	public void setClasse(Collection<Classe> classe) {
		this.classe = classe;
	}



	public Set<Etudiant> getListeEtudi() {
		return listeEtudi;
	}



	public void setListeEtudi(Set<Etudiant> listeEtudi) {
		this.listeEtudi = listeEtudi;
	}






	 
	 
	
	
	
}
