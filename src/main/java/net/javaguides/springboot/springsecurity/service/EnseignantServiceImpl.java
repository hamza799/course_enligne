package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.Etudiant;
import net.javaguides.springboot.springsecurity.repository.EnseignantJpaRepository;

@Service
public class EnseignantServiceImpl implements EnseignantService{

	
	@Autowired
	private EnseignantJpaRepository enseignantJpaRepository;
	
	@Override
	public void saveEnseignant(Enseignant enseignant) {
		// TODO Auto-generated method stub
		enseignantJpaRepository.save(enseignant);
	}

	@Override
	public List<Enseignant> findAllEnseignant() {
		// TODO Auto-generated method stub
		return enseignantJpaRepository.findAll();
	}
	
	
	public Enseignant getEnseignantByIdUser(Long idUser)
	{
		return enseignantJpaRepository.getEnseignantByIdUser(idUser);
	}

}
