package it.maricazocco.MyEXE_SpringRest_JPA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;
import it.maricazocco.MyEXE_SpringRest_JPA.service.ServiceCliente;

@RestController
@RequestMapping("/clientecontroller")
public class ControllerCliente {
	
	@Autowired
	private ServiceCliente myservice;
	
	
	@PostMapping("/save")
	public void save(@RequestBody Cliente c) {
		myservice.save(c);
	}
	
	@PutMapping("/update")
	public void update(@RequestParam String nome, String cognome, String cartaDiCredito, int id) {
		myservice.update(nome, cognome, cartaDiCredito, id);
	}
	
	@DeleteMapping("/deleteById")
	public void deleteById(@RequestParam int id) {
		myservice.deleteById(id);
	}
	
	@GetMapping("/findAll")
	public List<Cliente> findAll() {
		return myservice.findAll();
	}
	

}
