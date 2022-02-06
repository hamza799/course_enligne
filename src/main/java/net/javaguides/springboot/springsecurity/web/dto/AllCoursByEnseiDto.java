package net.javaguides.springboot.springsecurity.web.dto;


import java.util.HashMap;
import java.util.List;




import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import net.javaguides.springboot.springsecurity.model.Cours;


public class AllCoursByEnseiDto {

	
	
	private List<Cours> result ;

	public AllCoursByEnseiDto(List<Cours> result) {
		super();
		this.result = result;
	}

	public AllCoursByEnseiDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<Cours> getResult() {
		return result;
	}

	public void setResult(List<Cours> result) {
		this.result = result;
	}
	
	
	
	
	
	
}
