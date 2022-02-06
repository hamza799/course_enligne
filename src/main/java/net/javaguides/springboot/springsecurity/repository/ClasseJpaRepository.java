package net.javaguides.springboot.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.springsecurity.model.Classe;


@Repository
public interface ClasseJpaRepository  extends  JpaRepository<Classe, Long>{

}
