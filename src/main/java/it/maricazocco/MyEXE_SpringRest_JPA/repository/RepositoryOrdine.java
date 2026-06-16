package it.maricazocco.MyEXE_SpringRest_JPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Ordine;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import jakarta.transaction.Transactional;


public interface RepositoryOrdine extends JpaRepository<Ordine, Integer>{
	
	@Transactional
	@Modifying
	@Query("UPDATE Ordine o SET o.prodotto = :prodotto, o.cliente = :cliente WHERE o.idOrdine = :idOrdine")
	public int update(Prodotto prodotto, Cliente cliente, int idOrdine);
	

}
