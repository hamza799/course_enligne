package net.javaguides.springboot.springsecurity.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Etudiant;

@Repository
public interface EtudiantJpaRepository extends  JpaRepository<Etudiant, Long>{

	
	

	 @Query(value = "SELECT * FROM etudiant c WHERE  c.classe_idclasse = :pclasse " , nativeQuery=true)
	 List<Etudiant> getEtudiantsByIdClasse(@Param("pclasse") Long pclasse);
}
