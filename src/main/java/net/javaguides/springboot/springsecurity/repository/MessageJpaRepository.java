package net.javaguides.springboot.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.springsecurity.model.Message;
import net.javaguides.springboot.springsecurity.model.actionmessage;

@Repository
public interface MessageJpaRepository  extends  JpaRepository<Message, Long>{

	
	
	
}
