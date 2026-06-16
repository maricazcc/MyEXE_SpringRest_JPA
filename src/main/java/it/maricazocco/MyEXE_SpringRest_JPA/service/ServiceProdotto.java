package it.maricazocco.MyEXE_SpringRest_JPA.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import it.maricazocco.MyEXE_SpringRest_JPA.repository.RepositoryProdotto;

@Service
public class ServiceProdotto {
	
	@Autowired
	private RepositoryProdotto myrepo;
	
	public void save(Prodotto p) {
		 myrepo.save(p);
	}
	
	public void update(String n, String m, double p, int id) {
		myrepo.update(n, m, p, id);
	}
	
	public void deleteById(int id) {
		myrepo.deleteById(id);
	}
	
	public List<Prodotto> findAll() {
		return myrepo.findAll();
	}
	
	public Page<Prodotto> findAllPageSizeDirSort(
			Integer page,
			Integer size,
			String dir,
			String sort) {
		Pageable pageable = PageRequest.of(page, size, Sort.Direction.fromString(dir), sort);
		return myrepo.findAll(pageable);		
	}	

}
