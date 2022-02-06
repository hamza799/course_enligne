package net.javaguides.springboot.springsecurity.web.dto;

public class CoursDto {

	

	private String descriptionCours;
	
	private String name;
	private String code;
	
	private String classe ;
	private String matiere;
	
	private String mediaFromUrl;

	public CoursDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CoursDto(String descriptionCours, String name, String code, String classe, String matiere,
			String mediaFromUrl) {
		super();
		this.descriptionCours = descriptionCours;
		this.name = name;
		this.code = code;
		this.classe = classe;
		this.matiere = matiere;
		this.mediaFromUrl = mediaFromUrl;
	}

	public String getDescriptionCours() {
		return descriptionCours;
	}

	public void setDescriptionCours(String descriptionCours) {
		this.descriptionCours = descriptionCours;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getClasse() {
		return classe;
	}

	public void setClasse(String classe) {
		this.classe = classe;
	}

	public String getMatiere() {
		return matiere;
	}

	public void setMatiere(String matiere) {
		this.matiere = matiere;
	}

	public String getMediaFromUrl() {
		return mediaFromUrl;
	}

	public void setMediaFromUrl(String mediaFromUrl) {
		this.mediaFromUrl = mediaFromUrl;
	}
	
	
	
	
}
