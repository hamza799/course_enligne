package net.javaguides.springboot.springsecurity.help;


import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.repository.UserRepository;
import net.javaguides.springboot.springsecurity.service.ActionMessageService;
import net.javaguides.springboot.springsecurity.web.dto.ActionMsgModel;



@Component
public class JournaleActionUser {

	
	 @Autowired
	 private UserRepository userRepository;
	
	 
	 @Autowired
	 private ActionMessageService actionMessageService;
	 
	 @Autowired 
	 private ActionMsgModel actionMsgModel ; 
	
	public void journaleActionUserMethod(String message , String action , String datee )
	{
		
		
		
	////journalisation
   	 Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String tenantdId = new String();
	
       if (principal instanceof UserDetails) {
       	Date date = new Date();
       	SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
       	System.out.println(formatter.format(date));
        String username = ((UserDetails)principal).getUsername();
        User user = userRepository.findByEmail(username);
        String usermsg = "  l'utilisateur :"+user.getFirstName()+"  "+user.getLastName()+"   ";
        
        	String msg = 	usermsg+"  "+message;
        		
        System.out.print(msg);
        actionMsgModel.setMessage(msg);
        actionMsgModel.setAction(action);
        actionMsgModel.setDate(date);
        actionMsgModel.setNom(user.getFirstName()+"  "+user.getLastName());
        actionMessageService.saveActionmsg(actionMsgModel);
        
         
       } else {
          String username = principal.toString();
          }
   	 
   	 ////fin journalisation
		
		
		
		
		
		
	}
}