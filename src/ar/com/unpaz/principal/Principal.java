package ar.com.unpaz.principal;
import java.util.List;

import ar.com.unpaz.model.CajaAhorro;
import ar.com.unpaz.model.Cuenta;
import ar.com.unpaz.model.CuentaSueldo;
import ar.com.unpaz.model.CuentaCorriente;
import ar.com.unpaz.model.LecturaArchivo;
import ar.com.unpaz.model.Persona;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//		new CuentaRuben = 
		LecturaArchivo archiv = new LecturaArchivo();
		
		
		
		List<String> lineas = archiv.leerArchivo();
		
		System.out.println(lineas);
		
		
		//--------------------Creamos y empezamos a relacionar entre las clases que tenemos creadas---------
		
		Persona personaUno = new Persona("Ruben","Del Viso", 1000);
		
		CuentaCorriente cuentaUno = new CuentaCorriente(123, 2045150, "Ruben Del Viso", -21111);
		//En este punto como CuentaCorriente es hija de Cuenta (toma todos los atributos de cuenta)
		//entonces es que puedo escribir todo lo que pide en el constructor la clase cuenta + los atriibutos que declare
		
		
		
		
		
	}
	
	
	
	
}
