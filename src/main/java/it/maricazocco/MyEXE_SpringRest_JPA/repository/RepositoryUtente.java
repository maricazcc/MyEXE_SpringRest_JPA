package it.maricazocco.MyEXE_SpringRest_JPA.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Utente;


public interface RepositoryUtente extends JpaRepository<Utente, Integer>{
	
	Optional<Utente> findByNomeAndPassword(String nome, String password);	
	
	

}
