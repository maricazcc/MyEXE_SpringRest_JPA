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
import it.maricazocco.MyEXE_SpringRest_JPA.model.Ordine;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import it.maricazocco.MyEXE_SpringRest_JPA.service.ServiceOrdine;


@RestController
@RequestMapping("/ordinecontroller")
public class ControllerOrdine {
	
	@Autowired
	private ServiceOrdine myservice;
	
	
	@PostMapping("/save")
	public void save(@RequestBody Ordine o) {
		myservice.save(o);
	}
	
	@PutMapping("/update")
	public void update(@RequestBody Ordine o, @RequestParam int id) {
		myservice.update(o.getProdotto(), o.getCliente(), id);
	}
	
	@DeleteMapping("/deleteById")
	public void deleteById(@RequestParam int id) {
		myservice.deleteById(id);
	}
	
	@GetMapping("/findAll")
	public List<Ordine> findAll() {
		return myservice.findAll();
	}

}
