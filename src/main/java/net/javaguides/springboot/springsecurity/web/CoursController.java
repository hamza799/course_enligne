package net.javaguides.springboot.springsecurity.web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.google.gson.JsonArray;

import net.javaguides.springboot.springsecurity.model.Cours;
import net.javaguides.springboot.springsecurity.model.Enseignant;
import net.javaguides.springboot.springsecurity.model.Etudiant;
import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.repository.UserRepository;
import net.javaguides.springboot.springsecurity.service.ClasseService;
import net.javaguides.springboot.springsecurity.service.CoursService;
import net.javaguides.springboot.springsecurity.service.EnseignantService;
import net.javaguides.springboot.springsecurity.service.EtudiantService;
import net.javaguides.springboot.springsecurity.web.dto.AllCoursByEnseiDto;
import net.javaguides.springboot.springsecurity.web.dto.CoursDto;
import net.javaguides.springboot.springsecurity.web.dto.EtudiantDtoTable;


@Controller
@RequestMapping("/cours")
public class CoursController {

	
	

	@Autowired
	FileStorage fileStorage;
	
	@Autowired
	CoursService coursService;
	
	@Autowired
	EtudiantService etudiantService;
	
	
	@Autowired
    private UserRepository userRepository;
	
	@Autowired
	private EnseignantService enseignantService;
	
	@Autowired
	private ClasseService classeService;
	
	private String extension ="";
	private String code ="";
	private String i ="";
	private FileInfo  fileinfo = null;
	
	 @ModelAttribute("courDto")
	    public CoursDto CoursDtoAdd() {
	        return new CoursDto();
	        
	        
	    }
	 
	 
	 
	 @GetMapping
	    public String showCoursDto( Model model ) {
		// model.addAttribute("courDto", new CoursDto()); 
	        return "acceuilEnseignant";
	    }

	 @PostMapping("/addCours")
	    public String registerpatient(@ModelAttribute("courDto") CoursDto coursDto,
	                                      BindingResult result , Model model ){

		 
	 try {
		   model.addAttribute("courDto", new CoursDto()); 
		 	model.addAttribute("classe", classeService.findAllClasse()); 
		   Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				   coursService.saveCours(coursDto, user );
		
			  }
			
			 } else {
			    String username = principal.toString();
			    }


	 } catch (Exception e) {
         System.out.println("Something went wrong.");
         return "erreurPage";
       }
     
	        return "redirect:/acceuilProf";
	    }
	 
	 

	    
	    @GetMapping("/getAllCoursByEnseign")
	    @CrossOrigin
	    public @ResponseBody AllCoursByEnseiDto   getAllCoursByEnseign( Model model ) throws JSONException, JsonParseException, JsonMappingException, IOException, SQLException
	    {
	      	List<Cours>	   resultJson = new ArrayList<Cours>();
	      	List<Object[]>	   resultJsonSorted = new ArrayList<Object[]>();
	      	JsonArray obj = null;
	      	JSONObject jsonObj = null ;
	      	JSONArray jsonArr = null ;
	      	AllCoursByEnseiDto result = new AllCoursByEnseiDto();
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	
	    	
	    
	      	model.addAttribute("courDto", new CoursDto()); 
			   
			   Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				  String tenantdId = new String();
				
				 if (principal instanceof UserDetails) {
				  String username = ((UserDetails)principal).getUsername();
				  User user = userRepository.findByEmail(username);
				  
				  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
				 
				  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
				  {
					  
					  if(coursService.findAllCours( user) != null )
					  {
						  resultJson = coursService.findAllCours( user);
					  }
					  else
					  {
						  	   resultJson = new ArrayList<Cours>();
					  }
					 	
			
				  }
				
				 } else {
				    String username = principal.toString();
				    }

					/*
					 * Etudiant itemEtud = new Etudiant(); itemEtud.setAdresse("fffgfd");
					 * itemEtud.setNom("hamza");
					 * itemEtud.setClasse(classeService.findAllClasse().get(1));
					 * etudiantService.saveEtudiant(itemEtud);
					 * 
					 * itemEtud = new Etudiant(); itemEtud.setAdresse("fffgfd");
					 * itemEtud.setNom("hamza");
					 * itemEtud.setClasse(classeService.findAllClasse().get(1));
					 * etudiantService.saveEtudiant(itemEtud);
					 * 
					 * itemEtud = new Etudiant(); itemEtud.setAdresse("fffgfd");
					 * itemEtud.setNom("hamza");
					 * itemEtud.setClasse(classeService.findAllClasse().get(1));
					 * etudiantService.saveEtudiant(itemEtud);
					 * 
					 * itemEtud = new Etudiant(); itemEtud.setAdresse("fffgfd");
					 * itemEtud.setNom("hamza");
					 * itemEtud.setClasse(classeService.findAllClasse().get(1));
					 * etudiantService.saveEtudiant(itemEtud);
					 * 
					 * itemEtud = new Etudiant(); itemEtud.setAdresse("fffgfd");
					 * itemEtud.setNom("hamza");
					 * itemEtud.setClasse(classeService.findAllClasse().get(1));
					 * etudiantService.saveEtudiant(itemEtud);
					 * 
					 */
	    	
	            
	            result.setResult(resultJson);
	          //prints the sorted string array in ascending order  
	         // System.out.println("this array sorted"+resultJson.get(0).getCode()); 
		    	return  result; 
	    	    	
	    }
	 
	
	    
	    @GetMapping("/getCours/{code}/{i}")
	    public String getCoursByCode( Model model ,@PathVariable String code,@PathVariable String i) throws IOException {
	    	
	    	this.code=code;
	    	this.i=i;
	    	List  fileInfos = new  ArrayList();
	    	if(fileStorage.loadFiles(code) == null)
	    	{
	    		model.addAttribute("files", new HashSet<String>(fileInfos) );
	    		model.addAttribute("color","/img/"+i+".jpg");
	    		model.addAttribute("codecours",code);
	    	 	model.addAttribute("classe", classeService.findAllClasse()); 
	    	}
	    	else
	    	{
	    		  
	    		 fileInfos = fileStorage.loadFiles(code).map(
						path ->	{
							
							String filename = path.getFileName().toString();
						    System.out.println("File extension fsdf is " + path.getNameCount());
							 int index = filename.lastIndexOf('.');
			                 if(index > 0) {
			                    extension = filename.substring(index + 1);
			                  
			                   System.out.println("File extension is " + extension);
			                 }
			                
			                 
			                 
			                 
							String url = MvcUriComponentsBuilder.fromMethodName(CoursController.class,
			                        "downloadFile", path.getFileName().toString(), code , i).build().toString();
							System.out.println("odpff");
							System.out.println("File extensionff is " +extension);
							if(!filename.equals("media") && extension != "")
							{System.out.println("File nlggg " + filename);
							  fileinfo =  new FileInfo(filename, url , extension); 
							  return fileinfo;
							}else
							{
								return new FileInfo();
							}
							
							
							
						}
					
						)
						.collect(Collectors.toList());
	    		
	    		for(int k= 0 ; k<fileStorage.GetMadiaFromUrl( this.code).size()  ; k++)
	    		{
	    			
	    			fileInfos.add(new FileInfo(fileStorage.GetMadiaFromUrl( this.code).get(k) ,fileStorage.GetMadiaFromUrl( this.code).get(k),"web"));
	    		}
	    		
	    		
	    		if(fileInfos.get(0).equals(new FileInfo()) )
	    		{
	    			fileInfos.remove(0);	
	    		}
	    	//	model.addAttribute("urls", fileStorage.GetMadiaFromUrl( this.code));
				model.addAttribute("files", new HashSet<String>(fileInfos));
			   	model.addAttribute("color","/img/"+i+".jpg");
			   	model.addAttribute("codecours",code);
			 	model.addAttribute("classe", classeService.findAllClasse()); 
			   	
	    	}
	    	
	    	  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  String libelle =  user.getEnseignant().getNom()+"-"+user.getEnseignant().getPrenon();
				 	model.addAttribute("prof",libelle);
		
			  }
			
			 } else {
			    String username = principal.toString();
			    }

	    	
			return "cours";

	    }
	    
		@GetMapping("/files/{filename}/{code}/{i}")
		public ResponseEntity downloadFile(@PathVariable String filename, @PathVariable String code, @PathVariable String i) {
			Resource file = fileStorage.loadFile(filename , code);
			return ResponseEntity.ok()
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
						.body(file);	
		}
		
		 @PostMapping("/upload") 
		 public String uploadMultipartFile(@RequestParam("files") MultipartFile[] files, Model model)
				  
		   { List<String> fileNames = null;
		   List<String> fileNamesExt = null;
		  
			
			try {
				
					 
		      fileNames = Arrays.asList(files)
		              .stream()
		              .map(file -> {
		              	fileStorage.store(file, this.code);
		              	
		              	
		              	
		  		     
		              	return file.getOriginalFilename();
		              })
		              .collect(Collectors.toList());
		      fileNames.addAll(fileNamesExt);
		      
		       
				model.addAttribute("message", "Files uploaded successfully!");
				model.addAttribute("files", fileNames); 
				model.addAttribute("color","/img/"+i+".jpg");
				model.addAttribute("codecours",code);
			 	model.addAttribute("classe", classeService.findAllClasse()); 
			
				}
			catch (Exception e) {
		  model.addAttribute("message", "Fail!"); model.addAttribute("files",
		  fileNames); }
		  
		  return "redirect:/cours/getCours/"+this.code+"/"+this.i;  }
		
	 
		 @PostMapping("/saveMedia")
		 public String saveCoursFromUrl(@ModelAttribute("courDto") CoursDto coursDto,BindingResult result , Model model)      
		 {
			 
			 fileStorage.saveMadiaFromUrl(coursDto.getMediaFromUrl()+" "+System.lineSeparator(), this.code);
			 System.out.println("this link "+coursDto.getMediaFromUrl());
			 
			 return "redirect:/cours/getCours/"+this.code+"/"+this.i;
		 }
	 

		 @PostMapping("/postMessagecours/{code}/{message}/")
		    public @ResponseBody String posterMessage(@ModelAttribute("courDto") CoursDto coursDto,
		                                      BindingResult result , Model model , @PathVariable String code,  @PathVariable String message) throws IOException{

			 
		 model.addAttribute("courDto", new CoursDto()); 
		   
		   Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  
				   coursService.AddMessageCoursByCode( coursService.getCoursByCode(code), message);
				   System.out.print( coursService.getCoursByCode(code).getDateCreation()+"messags:"+message);
		
			  }
			
			 } else {
			    String username = principal.toString();
			    }
	     
		        return "Message poster avec succes";
		    }
		 
		 
		 @PostMapping("/getEtudiantByClasse/{code}/{classeId}/")
		    public @ResponseBody  List<Etudiant> getEtudiantByClasse(@ModelAttribute("courDto") CoursDto coursDto,
		                                      BindingResult result , Model model , @PathVariable String code,  @PathVariable Long classeId) throws IOException{

			 List<Etudiant> result2 = null;
		 model.addAttribute("courDto", new CoursDto()); 
		   
		   Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  
				  result2=  etudiantService.getEtudiantsByIdClasse(classeId);
				  System.out.print(classeId+"list etu:"+result2.size());
		
				  
				  
			  }
			
			 } else {
			    String username = principal.toString();
			    }
	     
		        return result2;
		    }
		 
		 

		 @RequestMapping(value = "/publierCoursForEtudiants/{code}/{classeId}/", method = RequestMethod.POST)  
		 public @ResponseBody  List<Etudiant> publierCoursForEtudiants(@ModelAttribute("courDto") CoursDto coursDto,
		                                      BindingResult result , Model model , @PathVariable String code,  @PathVariable Long classeId,@RequestBody  EtudiantDtoTable[]  etudiantDtoTable ) throws IOException{

			 List<Etudiant> result2 = new ArrayList<Etudiant>();

			 System.out.print("step1 : ");
			 
			 model.addAttribute("courDto", new CoursDto()); 
		   
		   Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			// 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  
				  System.out.print("step2 : ");
				  result2=  etudiantService.getEtudiantsByIdClasse((classeId));
				  System.out.print("step3 : ");
				  Set<Cours> coursList = null ;
	
				  System.out.print(classeId+"step4 : "+result2.size());
				  for(int h= 0 ; h< result2.size(); h++ )
				  { 
					  System.out.print("step5 : ");  
					  System.out.print(result2.get(h).getIdetud() +"equalff hama ");
					  System.out.print("step6 : ");
					  for(int k = 0 ; k< etudiantDtoTable.length; k++ ) {
						  System.out.print("step7 : ");
						  System.out.print(result2.get(h).getIdetud() +"equal hama "+Long.parseLong(etudiantDtoTable[k].getId()));
							  if(result2.get(h).getIdetud() == Long.parseLong(etudiantDtoTable[k].getId()))
							  { System.out.print("step8 : ");

							  coursList = result2.get(h).getListCours();
							  coursList.add(coursService.getCoursByCode(code));
						
								  result2.get(h).setListCours(coursList);
								  System.out.print("inchlla ok h ya rabbb "+result2.get(h).getListCours());
							  etudiantService.saveEtudiant( result2.get(h));
							  }
						  }
						 
 }
					  
		
			  }
			
			 } else {
			    String username = principal.toString();
			    }
	     
		        return result2;
		    }
		 
		 //////////////////////////////////////////////////////////////////////////////////////

		 @RequestMapping(value = "/acceuilEleve", method = RequestMethod.GET)  
		    public String showCoursEleve( Model model ) {
			// model.addAttribute("courDto", new CoursDto()); 
			 model.addAttribute("listensei",enseignantService.findAllEnseignant() );
		        return "acceuilEleve";
		    }

		 
		 
		 @RequestMapping(value = "/getAllCoursByens/{enseignId}", method = RequestMethod.GET)  
		    public  @ResponseBody AllCoursByEnseiDto  showCoursEleve(  @PathVariable Long enseignId ,Model model ) {
			// model.addAttribute("courDto", new CoursDto()); 
			 
			 	List<Cours>	   resultJson = new ArrayList<Cours>();
			 	List<Enseignant>	   enseiList = new ArrayList<Enseignant>();
			 	AllCoursByEnseiDto result = new AllCoursByEnseiDto();
			 	
			 	
			 Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_ELEVE"))
			  {
				  
				  if(coursService.findAllCoursByIdEnsein(enseignId) != null )
				  {
					  
					 // enseiList = enseignantService.findAllEnseignant();
					
					  resultJson = coursService.findAllCoursByIdEnsein(enseignId);
				  }
				  else
				  {
					  	   resultJson = new ArrayList<Cours>();
				  }
				 	
		
			  }
			
			 } else {
			    String username = principal.toString();
			    }
			 
			 
			 
			 
			 
			  result.setResult(resultJson);
			 
		        return result;
		    }
}
