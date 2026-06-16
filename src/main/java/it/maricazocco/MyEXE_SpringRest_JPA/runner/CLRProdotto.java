package it.maricazocco.MyEXE_SpringRest_JPA.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import it.maricazocco.MyEXE_SpringRest_JPA.controller.ControllerProdotto;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Prodotto;


@Component
@Order(2)
public class CLRProdotto implements CommandLineRunner {
	
	@Autowired
	private ControllerProdotto mycon;

	@Override
	public void run(String... args) throws Exception {
		
		/*Prodotto p = new Prodotto ("TV", "Samsung", 998);
		mycon.save(p);
		Prodotto p1 = new Prodotto ("Telefono", "BRONDI", 792);
		mycon.save(p1);
		Prodotto p2 = new Prodotto ("Monitor", "DELL", 495);
		mycon.save(p2);
		Prodotto p3 = new Prodotto ("Smartphone", "Apple", 1399);
		mycon.save(p3);
		Prodotto p4 = new Prodotto ("Computer", "Lenovo", 699);
		mycon.save(p4);
		Prodotto p5 = new Prodotto ("Laptop", "HP", 678);
		mycon.save(p5);
		Prodotto p6 = new Prodotto ("Fotocamera", "Sony", 277);
		mycon.save(p6);
		Prodotto p7 = new Prodotto ("Smartwatch", "Apple", 800);
		mycon.save(p7);
		Prodotto p8 = new Prodotto ("Cuffie", "Xiaomi", 120);
		mycon.save(p8);*/
		
	}

}
