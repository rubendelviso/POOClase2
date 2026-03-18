package ar.com.unpaz.model;

//Desde aca podemos ver como heredo los atributos de la clase "cuenta", es decir yo ahora podria usar metodos y atributos de la clase cuenta
public class CuentaCorriente extends Cuenta{
	
	
	//private double numeroCuenta;
	//private int cbu;
	//private String Alias;
	private int descubierto;
	
	public CuentaCorriente(int numeroCuenta, int Cbu, String titular, int descubierto) {
		super(numeroCuenta, Cbu, titular);
		
		
	}

	

	public int getdescubierto() {
		return descubierto;
	}

	public void setDescubierto(int descubierto) {
		this.descubierto = descubierto;
	}
}
