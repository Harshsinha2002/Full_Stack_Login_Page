package com.spring.Full_Stack_Login_Page.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.Full_Stack_Login_Page.Entity.LoginEntity;
import com.spring.Full_Stack_Login_Page.Repository.LoginRepository;
import com.spring.Full_Stack_Login_Page.Service.LoginService;

@Controller
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	@Autowired
	LoginRepository repository;
	
	@GetMapping("/")
	public String getLoginPage()
	{
		return "LoginPage";
	}
	
	@GetMapping("/forgotpassword")
	public String getForgotPasswordPage()
	{
		return "ForgotPassword";
	}
	
	@GetMapping("/home")
    public String homePage(@AuthenticationPrincipal OAuth2User user, Model model) {
    	System.out.println(user);
    	System.out.println(user.getAttribute("name") + " " + user.getAttribute("email") + " " + user.getAttribute("given_name"));
    	
    	if(user.getAttribute("email") == null) {
    		model.addAttribute("name", user.getAttribute("name"));
            model.addAttribute("email", user.getAttribute("login"));
    	}
    	
    	else {
    		model.addAttribute("name", user.getAttribute("name"));
    		model.addAttribute("email", user.getAttribute("email"));
    	}
        return "home"; // loads home.html
    }
	
	@PostMapping("/signIn")
	public String signInWithUsernameAndPassword(@RequestParam("email") String email, @RequestParam("password") String password, Model model) {
		System.out.print(email);
		
		if(repository.existsByEmail(email) == false)
		{
			model.addAttribute("errorWrongEmail", "ERROR! : Wrong email ID entered.."); 
			return "LoginPage";
		}
		
		LoginEntity userLogin = repository.findByEmail(email); 
		
		if(!userLogin.getPassword().equals(password))
		{
			model.addAttribute("errorPassword", "ERROR! : Wrong password entered.."); 
			return "LoginPage";
		}
		
		model.addAttribute("name", userLogin.getFullName());
		model.addAttribute("email", userLogin.getEmail());
		return "home";
	}
	
	 @PostMapping("/signUp")
	 public String signUpNewUser(LoginEntity userSignUp, Model model) {
		if(repository.existsByEmail(userSignUp.getEmail()) == true) {
			model.addAttribute("errorSignUp", "ERROR! : Email ID entered already exists..");
			return "LoginPage";
		}
		repository.save(userSignUp);
		model.addAttribute("SuccessSignUp", "Congratulations! User Created Sucessfully..");
		return "LoginPage";
	 }
	 
	 @GetMapping("/getOTP/{email}")
	 @ResponseBody
	 public ResponseEntity<Map<String, String>> getOtp(@PathVariable String email) {
		 
		 Map<String, String> response = new HashMap<>();
		 
		 if(repository.existsByEmail(email)== false)
		 {
			 response.put("error", "error");
			 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		 }
		 
	     String otp = loginService.generateOTPAndSendEmail(email); // your service logic
	     System.out.print(otp);
	     response.put("getOTP", otp);
	     return ResponseEntity.ok(response);
	 }
	 
	 @PostMapping("/resetpassword")
	 @ResponseBody
	 public ResponseEntity<Map<String, String>> resetPassword(@RequestBody LoginEntity user){
		 LoginEntity userPasswordRest = repository.findByEmail(user.getEmail());
		 userPasswordRest.setPassword(user.getPassword());
		 
		 repository.save(userPasswordRest);
		 
	     Map<String, String> response = new HashMap<>();
	     response.put("success", "success");
	     return ResponseEntity.ok(response);
	 }
}
