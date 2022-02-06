package net.javaguides.springboot.springsecurity.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Enseignant;

@Repository
public interface CoursJpaRepository extends  JpaRepository<Cours, Long>{

	
	 @Query(value = "SELECT * FROM cours c WHERE  c.enseignant_idensei = :pid " , nativeQuery=true)
	 List<Cours> getCoursByIdEnseign(@Param("pid") Long pensein);
	 
	 @Query(value = "SELECT * FROM cours c WHERE  c.code = :pcode " , nativeQuery=true)
	 Cours getCoursByCode(@Param("pcode") String pcode);
	 
	 @Query(value = " update cours set message=:pmsg where code=:pcode; " , nativeQuery=true)
	 void UpdateMessageCoursByCode(@Param("pcode") String pcode, @Param("pmsg") String pmsg);
	
	 

}
