package it.maricazocco.MyEXE_SpringRest_JPA.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Ordine;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import it.maricazocco.MyEXE_SpringRest_JPA.repository.RepositoryOrdine;


@Service
public class ServiceOrdine {
	
	@Autowired
	private RepositoryOrdine myrepo;
	
	public void save(Ordine o) {
		 myrepo.save(o);
	}
	
	public void update(Prodotto p, Cliente c, int id) {
		myrepo.update(p, c, id);
	}
	
	public void deleteById(int id) {
		myrepo.deleteById(id);
	}
	
	public List<Ordine> findAll() {
		return myrepo.findAll();
	}

}
