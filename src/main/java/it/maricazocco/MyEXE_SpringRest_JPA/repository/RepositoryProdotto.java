package it.maricazocco.MyEXE_SpringRest_JPA.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;
import jakarta.transaction.Transactional;

public interface RepositoryProdotto extends JpaRepository<Prodotto, Integer>{
	
	@Transactional
	@Modifying
	@Query("UPDATE Prodotto p SET p.nome = ?1, p.marca = ?2, p.prezzo = ?3 WHERE p.idProdotto = ?4")
	void update(String nome, String marca, double prezzo, int idProdotto);
	
	/* Pageable */
	// Ritorna il risultato in Page
	public Page<Prodotto> findAll(Pageable pageable);
	//public Page<MyUser> findByNome(String nome, Pageable pageable);
	
	/* Sort */
	// Formula: findBy + OrderBy + NomeColonna + Ordinamento(Asc/Desc)
	public Page<Prodotto> findByOrderByNomeDesc(Pageable pageable);
		

}
