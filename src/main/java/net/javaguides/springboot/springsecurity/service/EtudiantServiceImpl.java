package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.springsecurity.model.Etudiant;
import net.javaguides.springboot.springsecurity.repository.EtudiantJpaRepository;

@Service
public class EtudiantServiceImpl implements EtudiantService {

	

	@Autowired 
	private  EtudiantJpaRepository etudiantJpaRepository;
	
	public void saveEtudiant(Etudiant etudiant)
	{
		etudiantJpaRepository.save(etudiant);	
	
	}
	
	
	public List<Etudiant>  findAllEtudiant(Etudiant etudiant)
	{
		return etudiantJpaRepository.findAll();	
	}
	
	public List<Etudiant> getEtudiantsByIdClasse(Long idclasse)
	{
		return etudiantJpaRepository.getEtudiantsByIdClasse(idclasse);
	}
}
