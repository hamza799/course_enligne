package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import net.javaguides.springboot.springsecurity.model.Classe;
import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.repository.ClasseJpaRepository;

public interface ClasseService {

	public List<Classe> findAllClasse();

}
