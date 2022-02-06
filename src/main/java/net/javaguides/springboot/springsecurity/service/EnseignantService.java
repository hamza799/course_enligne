package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.Etudiant;

public interface EnseignantService {

	
	public void saveEnseignant(Enseignant enseignant);
	
	public List<Enseignant>  findAllEnseignant();
	
	public Enseignant getEnseignantByIdUser(Long idUser);
	
	
}
