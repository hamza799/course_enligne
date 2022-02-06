package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import net.javaguides.springboot.springsecurity.model.Devoir;
import net.javaguides.springboot.springsecurity.model.Enseignant;

public interface DevoirService {

	
	public void saveDevoir(Devoir devoir);
	
	public List<Devoir>  findAllDevoir(Devoir devoir);
}
