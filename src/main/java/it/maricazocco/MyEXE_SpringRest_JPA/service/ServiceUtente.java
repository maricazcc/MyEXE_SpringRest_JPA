package it.maricazocco.MyEXE_SpringRest_JPA.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Utente;
import it.maricazocco.MyEXE_SpringRest_JPA.repository.RepositoryUtente;

@Service
public class ServiceUtente {
	
	@Autowired
	private RepositoryUtente myrepo;
	
	public void register(Utente u) {
		myrepo.save(u);
	}
	
	public String login(Utente u) {
		Optional<Utente> utente = myrepo.findByNomeAndPassword(u.getNome(), u.getPassword());
		return utente.isPresent() ? "Login effettuato" : "Nome e/o Password errati";		
	}

}
