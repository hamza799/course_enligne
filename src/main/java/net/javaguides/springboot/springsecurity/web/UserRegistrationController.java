package net.javaguides.springboot.springsecurity.web;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import net.javaguides.springboot.springsecurity.help.JournaleActionUser;
import net.javaguides.springboot.springsecurity.model.Role;
import net.javaguides.springboot.springsecurity.model.User;
import net.javaguides.springboot.springsecurity.service.UserService;
import net.javaguides.springboot.springsecurity.web.dto.UserRegistrationDto;





@Controller
@RequestMapping("/registration")
public class UserRegistrationController {

	
	
	
	@Autowired
	private JournaleActionUser journaleActionUser ;
	
    @Autowired
    private UserService userService;

    @ModelAttribute("user")
    public UserRegistrationDto userRegistrationDto() {
        return new UserRegistrationDto();
    }

    @GetMapping
    public String showRegistrationForm(Model model) {
        return "registration";
    }

    @PostMapping
    public String registerUserAccount(@ModelAttribute("user") @Valid UserRegistrationDto userDto,
                                      BindingResult result){

        User existing = userService.findByEmail(userDto.getEmail());
        if (existing != null){
            result.rejectValue("email", null, "There is already an account registered with that email");
        }

        if (result.hasErrors()){
            return "registration";
        }
        
     
		 Collection<Role> roles = new ArrayList<Role>() ; Role role = new Role() ;
		 role.setName("assistant"); roles.add(role);
		 

        userService.save(userDto);
        
        User user = new User() ;
     	 Date date = new Date();
         	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
     	 String msg = " a fait un ajoutr d'un nouveaux utilisateur :   "+userDto.getFirstName()+" "+userDto.getLastName()
 	       		
 	        		+"  : à l'heure :"+formatter.format(date); 
     	 
     	 
     	 
     	journaleActionUser.journaleActionUserMethod(msg , "ajout d'un nouveau utulisdateur " , formatter.format(date));
        
        
        
        return "redirect:/registration?success";
    }
    

}
