package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.springsecurity.model.Devoir;
import net.javaguides.springboot.springsecurity.repository.DevoirJpaRepository;

@Service
public class DevoirServiceImp  implements  DevoirService{

	
	@Autowired
	private DevoirJpaRepository devoirJpaRepository;
	
	@Override
	public void saveDevoir(Devoir devoir) {
		// TODO Auto-generated method stub
		devoirJpaRepository.save(devoir);
	}

	@Override
	public List<Devoir> findAllDevoir(Devoir devoir) {
		// TODO Auto-generated method stub
		return devoirJpaRepository.findAll();
	}

}
