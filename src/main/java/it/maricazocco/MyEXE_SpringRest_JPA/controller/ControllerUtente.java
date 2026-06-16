package it.maricazocco.MyEXE_SpringRest_JPA.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Utente;
import it.maricazocco.MyEXE_SpringRest_JPA.service.ServiceUtente;

@RestController
@RequestMapping("/utentecontroller")
public class ControllerUtente {
	
	@Autowired
	private ServiceUtente myservice;
	
	@PostMapping("/register")
	public void register(@RequestBody Utente u) {
		myservice.register(u);
	}
	
	@GetMapping("/login")
	public String login(@RequestBody Utente u) {
		return myservice.login(u);
	}
	

}
