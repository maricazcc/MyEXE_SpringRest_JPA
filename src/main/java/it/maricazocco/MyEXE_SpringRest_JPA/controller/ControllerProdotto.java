package it.maricazocco.MyEXE_SpringRest_JPA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import it.maricazocco.MyEXE_SpringRest_JPA.service.ServiceProdotto;


@RestController
@RequestMapping("/prodottocontroller")
public class ControllerProdotto {
	
	@Autowired
	private ServiceProdotto myservice;
	
	
	@PostMapping("/save")
	public void save(@RequestBody Prodotto p) {
		myservice.save(p);
	}
	
	@PutMapping("/update")
	public void update(@RequestParam String nome, String marca, double prezzo, int id) {
		myservice.update(nome, marca, prezzo, id);
	}
	
	@DeleteMapping("/deleteById")
	public void deleteById(@RequestParam int id) {
		myservice.deleteById(id);
	}
	
	@GetMapping("/findAll")
	public List<Prodotto> findAll() {
		return myservice.findAll();
	}
	
	@GetMapping("/findallpagesizedirsort")
	public Page<Prodotto> findAllPageSizeDirSort(
			@RequestParam(defaultValue = "0") Integer page,
			@RequestParam(defaultValue = "2") Integer size,
			@RequestParam(defaultValue = "desc") String dir,
			@RequestParam(defaultValue = "eta") String sort) {
		return myservice.findAllPageSizeDirSort(page, size, dir, sort);
	}

}
