package com.appsoft.springproject.controller;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.appsoft.springproject.model.User;
import com.appsoft.springproject.repository.ProductRepository;
import com.appsoft.springproject.service.UserService;
import com.appsoft.springproject.utils.VerifyRecaptcha;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class UserController {
	
	//private final Logger log = LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private ProductRepository prodRepo;

	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String index(Model model) {
		
		model.addAttribute("prodList",prodRepo.findAll());
		return "CustomerHome";
	}

	@GetMapping("/login" )
	public String getLogin() {

		log.info("-------- user login page -----------");
		return "LoginForm";
	}
	
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User u, Model model, HttpSession session,@RequestParam("g-recaptcha-response") String gCode) throws IOException {
		
		if(VerifyRecaptcha.verify(gCode)) {
			
		
		User usr = userService.login(u.getUsername(), u.getPassword());
		if(usr != null) {
			
			log.info("---------- login success------------");
			session.setAttribute("activeuser", usr);
			session.setMaxInactiveInterval(50);
			
			//model.addAttribute("uname",usr.getFname());
			
			if(usr.getRole().equals("CUSTOMER")){
				
				model.addAttribute("prodList",prodRepo.findAll());
				return "CustomerHome";
			}
			
			return "Home";
		}else {
			log.info("-----------login failed------------");
			model.addAttribute("error","user not found !!");
			return "LoginForm";
		}
		}
		
		log.info("-----------login failed------------");
		model.addAttribute("error","You are Robot !!");
		return "LoginForm";
	}
	
	
	
	@GetMapping("/signup")
	public String getSignup() {

		return "SignupForm";
	}

	@PostMapping("/signup")
	public String postSignup(@ModelAttribute User u) {

		//TODO : check user if already exist
		userService.signup(u);

		return "LoginForm";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		
		session.invalidate();//session clear
		
		return "LoginForm";
	}
	
	@GetMapping("/profile")
	public  String getProfile() {
		
		return "Profile";
	}

}
