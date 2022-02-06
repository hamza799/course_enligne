package net.javaguides.springboot.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Enseignant;


@Repository
public interface EnseignantJpaRepository extends  JpaRepository<Enseignant, Long>{

	
	 @Query(value = "SELECT * FROM enseignant c WHERE  c.id = :pid " , nativeQuery=true)
	  Enseignant getEnseignantByIdUser(@Param("pid") Long puser);
}
