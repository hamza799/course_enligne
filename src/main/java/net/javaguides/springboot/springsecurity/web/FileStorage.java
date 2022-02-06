package net.javaguides.springboot.springsecurity.web;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;
 
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import net.javaguides.springboot.springsecurity.model.User;
 
public interface FileStorage {
	public void store(MultipartFile file ,String code);
	public Resource loadFile(String filename ,String code);
	public void deleteAll();
	public void init(String code);
	public Stream<Path> loadFiles( String code);
	public String saveMadiaFromUrl(String  url , String code );
	public ArrayList<String> GetMadiaFromUrl( String code );
}
