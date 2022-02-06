package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Devoir;
import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.web.dto.CoursDto;

public interface CoursService {

	

	
	public void saveCours(CoursDto cours , User user );
	
	public List<Cours>  findAllCours(User user );
	
	public Cours getCoursByCode(String code);
	
	public void UpdateMessageCoursByCode(String code , String msg) ;
	
	public void AddMessageCoursByCode(Cours cours , String msg) ;
	
	public List<Cours> findAllCoursByEnsein(Enseignant   ensei );
	
	public List<Cours> findAllCoursByIdEnsein(Long  enseid );
}
