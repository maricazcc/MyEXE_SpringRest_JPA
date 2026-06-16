package it.maricazocco.MyEXE_SpringRest_JPA.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import it.maricazocco.MyEXE_SpringRest_JPA.controller.ControllerCliente;
import it.maricazocco.MyEXE_SpringRest_JPA.model.Cliente;

@Component
@Order(1)
public class CLRCliente implements CommandLineRunner{
	
	@Autowired
	private ControllerCliente mycon;

	@Override
	public void run(String... args) throws Exception {
		
		/*Cliente c = new Cliente ("Mara", "Bianchi", "1234");
		mycon.save(c);
		Cliente c1 = new Cliente ("Sara", "Verdi", "4321");
		mycon.save(c1);
		Cliente c2 = new Cliente ("Giovanni", "Blu", "1784");
		mycon.save(c2);
		Cliente c3 = new Cliente ("Lorenzo", "Rossi", "1294");
		mycon.save(c3);
		Cliente c4 = new Cliente ("Martina", "Gialli", "1135");
		mycon.save(c4);
		Cliente c5 = new Cliente ("Simone", "Bruno", "0834");
		mycon.save(c5);
		Cliente c6 = new Cliente ("Paolo", "Neri", "3810");
		mycon.save(c6);
		Cliente c7 = new Cliente ("Luca", "Marroni", "0386");
		mycon.save(c7);
		Cliente c8 = new Cliente ("Giuseppe", "Celesti", "3456");
		mycon.save(c8);*/		
		
	}

}
