package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.springsecurity.model.Classe;
import net.javaguides.springboot.springsecurity.repository.ClasseJpaRepository;

@Service
public class ClasseServiceImp  implements ClasseService{

	

	@Autowired 
	private ClasseJpaRepository classeJpaRepository ;
	
	@Override
	public List<Classe> findAllClasse()
	{
		// TODO Auto-generated method stub
		
	 return classeJpaRepository.findAll();
	}
	
	
	
}
