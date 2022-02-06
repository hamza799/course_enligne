package net.javaguides.springboot.springsecurity.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Message {

	  @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
		private Long idmessage;
	
	    private String dateCreation; 
		
		private String descriptionMessages;
		
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JsonBackReference
	    private Cours cours;


		public Long getIdmessage() {
			return idmessage;
		}


		public void setIdmessage(Long idmessage) {
			this.idmessage = idmessage;
		}


		public String getDateCreation() {
			return dateCreation;
		}


		public void setDateCreation(String dateCreation) {
			this.dateCreation = dateCreation;
		}


		public String getDescriptionMessages() {
			return descriptionMessages;
		}


		public void setDescriptionMessages(String descriptionMessages) {
			this.descriptionMessages = descriptionMessages;
		}


		public Cours getCours() {
			return cours;
		}


		public void setCours(Cours cours) {
			this.cours = cours;
		}

	
}
