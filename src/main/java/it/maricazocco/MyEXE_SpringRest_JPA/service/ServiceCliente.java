package it.maricazocco.MyEXE_SpringRest_JPA.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;
import it.maricazocco.MyEXE_SpringRest_JPA.repository.RepositoryCliente;

@Service
public class ServiceCliente {
	
	@Autowired
	private RepositoryCliente myrepo;
	
	
	public void save(Cliente c) {
		 myrepo.save(c);
	}
	
	public void update(String n, String c, String cc, int id) {
		myrepo.update(n, c, cc, id);
	}
	
	public void deleteById(int id) {
		myrepo.deleteById(id);
	}
	
	public List<Cliente> findAll() {
		return myrepo.findAll();
	}

}
