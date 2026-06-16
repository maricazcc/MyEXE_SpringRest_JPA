package it.maricazocco.MyEXE_SpringRest_JPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;
import jakarta.transaction.Transactional;

public interface RepositoryCliente extends JpaRepository<Cliente, Integer>{
	
	@Transactional
	@Modifying
	@Query("UPDATE Cliente c SET c.nome = ?1, c.cognome = ?2, c.cartaDiCredito = ?3 WHERE c.idCliente = ?4")
	void update(String nome, String cognome, String cartaDiCredito, int idCliente);
	

}
