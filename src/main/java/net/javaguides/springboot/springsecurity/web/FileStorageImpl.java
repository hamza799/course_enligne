package net.javaguides.springboot.springsecurity.web;


import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.repository.UserRepository;

@Service
public class FileStorageImpl implements FileStorage{
	
	Logger log = LoggerFactory.getLogger(this.getClass().getName());
	private  Path rootLocation = Paths.get("filestorage");
	
	@Autowired
    private UserRepository userRepository;
	
	
	@Override
	public void store(MultipartFile file , String code){
		try {
			
			rootLocation = Paths.get("filestorage");
			System.out.print("66666666666666666"+this.rootLocation.toString());
			
			
			
			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  File theDir = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
			
				  
				  if (!theDir.exists()){
				    theDir.mkdirs();
				  
				}

				  File f = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code+"\\media\\media.txt");

				  f.getParentFile().mkdirs(); 
				  f.createNewFile();
			
				    this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
	            Files.copy(file.getInputStream(), this.rootLocation.resolve(file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);
	           
	            System.out.print("7777777777777");
	        	this.rootLocation = Paths.get("filestorage");
			  }
			
			 } else {
			    String username = principal.toString();
			    }
			
        } catch (Exception e) {
        	throw new RuntimeException("FAIL! -> message = " + e.getMessage());
        }
	}
	
	@Override
    public Resource loadFile(String filename , String code ) {
        try {
        	rootLocation = Paths.get("filestorage");
        	  Resource resource = null; 
			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  
				  File theDir = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
					 if (theDir.exists()){ 
						 this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
				           

				            Path file = this.rootLocation.resolve(filename);
				             resource = new UrlResource(file.toUri());
						 }
			
				    
	        	
			  }
			
			 } else {
			    String username = principal.toString();
			    }
        	
            if(resource.exists() || resource.isReadable()) {
                return resource;
            }else{
            	throw new RuntimeException("FAIL!");
            }
        } catch (MalformedURLException e) {
        	throw new RuntimeException("Error! -> message = " + e.getMessage());
        }
    }
    
	@Override
    public void deleteAll() {
        FileSystemUtils.deleteRecursively(this.rootLocation.toFile());
    }

	@Override
    public void init(String code ) {
        try {
        	
        	rootLocation = Paths.get("filestorage");

			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				
				
			
				    this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
	           
				    Files.createDirectory(this.rootLocation);
	        	
			  }
			
			 } else {
			    String username = principal.toString();
			    }
           
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage!");
        }
    }

	@Override
	public Stream<Path> loadFiles(String  code ) {
        try {
        	Stream<Path>  result = null;
        	rootLocation = Paths.get("filestorage");
        	 
			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user ok ok ok  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  File theDir = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
					 if (theDir.exists()){ 
						 this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
						   result = Files.walk(this.rootLocation, 1)
						             .filter(path -> !path.equals(this.rootLocation))
						             .map(this.rootLocation::relativize);
						   System.out.print("rootlocation hamza : "+result.toString());
						 }  
	        	
			  }
			
			 } else {
			    String username = principal.toString();
			    }
			 
			 
			
			 if(result != null)
			 {
				 System.out.print("user ok ok ok  not nul: "+result );
				 return result;
			 }
			 else {
				 return null;
			 }
			 
        }
        catch (IOException e) {
        	throw new RuntimeException("\"Failed to read stored file"+e);
        }
	}
	
	
	@Override
	public String saveMadiaFromUrl(String  url ,String code ) {
		
	try {
			
			rootLocation = Paths.get("filestorage");
			System.out.print("66666666666666666"+this.rootLocation.toString());
			
			
			
			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  File theDir = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
				if (!theDir.exists()){
				    theDir.mkdirs();
				   
				}
				
				File f = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code+"\\media\\media.txt");
				if (!f.exists()){
					f.getParentFile().mkdirs(); 
					  f.createNewFile();
				   
				}
				  
				    this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
	           
				    
				    
				    Files.write(Paths.get(this.rootLocation+"\\media\\media.txt"), url.getBytes(), StandardOpenOption.APPEND);
				  
	        	this.rootLocation = Paths.get("filestorage");
			  }
			
			 } else {
			    String username = principal.toString();
			    }
			
        } catch (IOException e) {
      	  System.out.print("erreur"+e );
        }
		return "";
	
	}
	
	@Override
	public ArrayList<String> GetMadiaFromUrl(String code ) {
		ArrayList<String> urls = new ArrayList<String>();
	try {
		
			rootLocation = Paths.get("filestorage");
			System.out.print("66666666666666666"+this.rootLocation.toString());
			
			
			
			  Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			  String tenantdId = new String();
			
			 if (principal instanceof UserDetails) {
			  String username = ((UserDetails)principal).getUsername();
			  User user = userRepository.findByEmail(username);
			  
			  System.out.print("user  pf: "+user.getRoles().get(0).getName() );
			 
			  if( user.getRoles().get(0).getName().equals("ROLE_PROF"))
			  {
				  File theDir = new File(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
				if (!theDir.exists()){
				    theDir.mkdirs();
				   
				}
				
			
				    this.rootLocation = Paths.get(this.rootLocation.toString()+"\\"+user.getEnseignant().getIdensei()+"\\"+code);
				    File myObj = new File(this.rootLocation+"\\media\\media.txt");
				      Scanner myReader = new Scanner(myObj);
				      while (myReader.hasNextLine()) {
				        String data = myReader.nextLine();
				        urls.add(data);
				        System.out.println(data);
				      }
				      myReader.close();
				    
				    
				
				  
	        	this.rootLocation = Paths.get("filestorage");
			  }
			
			 } else {
			    String username = principal.toString();
			    }
			
        } catch (IOException e) {
      	  System.out.print("erreur"+e );
        }
		return urls;
	
	}
}