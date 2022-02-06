package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import net.javaguides.springboot.springsecurity.model.Etudiant;
import net.javaguides.springboot.springsecurity.repository.EtudiantJpaRepository;

public interface EtudiantService {

	public void saveEtudiant(Etudiant etudiant);
	
	public List<Etudiant>  findAllEtudiant(Etudiant etudiant);
	
	
	public List<Etudiant> getEtudiantsByIdClasse(Long idclasse);
}
