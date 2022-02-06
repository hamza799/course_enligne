package net.javaguides.springboot.springsecurity.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.Message;
import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.repository.CoursJpaRepository;
import net.javaguides.springboot.springsecurity.repository.EnseignantJpaRepository;
import net.javaguides.springboot.springsecurity.repository.MessageJpaRepository;
import net.javaguides.springboot.springsecurity.web.dto.CoursDto;

@Service
public class CoursServiceImpl implements CoursService  {

	
	@Autowired
	private MessageJpaRepository messageJpaRepository;
	
	@Autowired
	private CoursJpaRepository coursJpaRepository;
	
	@Autowired
	private EnseignantJpaRepository enseignantJpaRepository ;
	
	@Autowired
	private EnseignantService enseignantService;
	
	@Override
	public void saveCours(CoursDto coursDto , User user) {
		
		Cours cours = new Cours();
		
		//cours.setClasse(coursDto.getClasse());
		cours.setCode(coursDto.getCode());
		cours.setName(coursDto.getName());
		cours.setDescriptionCours(null);
		cours.setMatiere(coursDto.getMatiere());
		cours.setDescriptionCours(coursDto.getDescriptionCours());
		
		
		
		cours.setEnseignant(enseignantService.getEnseignantByIdUser(user.getId()));
		
	
		
		Date date = new Date();
       	SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
       	System.out.println(formatter.format(date));
		cours.setDateCreation(formatter.format(date));
		// TODO Auto-generated method stub
		coursJpaRepository.save(cours);
	}

	@Override
	public List<Cours> findAllCours(User user) {
		// TODO Auto-generated method stub
		
		Enseignant   ensei = enseignantJpaRepository.getEnseignantByIdUser(user.getId());
		return coursJpaRepository.getCoursByIdEnseign(ensei.getIdensei());
	}
	
	@Override
	public List<Cours> findAllCoursByEnsein(Enseignant   ensei ) {
		
		return coursJpaRepository.getCoursByIdEnseign(ensei.getIdensei());
	}
	
	@Override
	public Cours getCoursByCode(String code) {
		// TODO Auto-generated method stub
		
		
		return coursJpaRepository.getCoursByCode(code);
	}
	
	@Override
	public void UpdateMessageCoursByCode(String code , String msg) {
		// TODO Auto-generated method stub
		
		
		 coursJpaRepository.UpdateMessageCoursByCode(code, msg);
	}
	
	
	@Override
	public void AddMessageCoursByCode(Cours cours , String msg) {
		// TODO Auto-generated method stub
		
		Message msgAdd = new Message();
		msgAdd.setCours(cours);	
		msgAdd.setDescriptionMessages(msg);
		
		Date date = new Date();
       	SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
       	System.out.println(formatter.format(date));
       	msgAdd.setDateCreation(formatter.format(date));
       	
       	
       	messageJpaRepository.save(msgAdd);
		
	}
	
	public List<Cours> findAllCoursByIdEnsein(Long  enseid )
	{
		return coursJpaRepository.getCoursByIdEnseign(enseid);
	}

}
