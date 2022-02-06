package net.javaguides.springboot.springsecurity.web;


import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import net.javaguides.springboot.springsecurity.web.FileStorage;
import net.javaguides.springboot.springsecurity.web.FileInfo;

@Controller
public class DownloadFileController {

	@Autowired
	FileStorage fileStorage;
	private String extension ="";
	/*
	 * Retrieve Files' Information
	 */
	@GetMapping("/files/{code}/{i}")
	public String getListFiles(Model model , @PathVariable String code  , @PathVariable String i) {
		List fileInfos = fileStorage.loadFiles(code).map(
				path ->	{
				
					String filename = path.getFileName().toString();
					int index = filename.lastIndexOf('.');
	                 if(index > 0) {
	                    extension = filename.substring(index + 1);
	                  
	                   System.out.println("File extension is " + extension);
	                 }
					String url = MvcUriComponentsBuilder.fromMethodName(DownloadFileController.class,
	                        "downloadFile", path.getFileName().toString(), code , i).build().toString();
					return new FileInfo(filename, url ,extension); 
				} 
				)
				.collect(Collectors.toList());
		
		model.addAttribute("files", fileInfos);
	   	model.addAttribute("color","/img/"+i+".jpg");
		return "cours";
	}
 
    /*
     * Download Files
     */

}