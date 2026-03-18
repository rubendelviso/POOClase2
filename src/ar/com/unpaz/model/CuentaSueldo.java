package ar.com.unpaz.model;

public class CuentaSueldo extends Cuenta{
	
	private int descubierto;
	
	public CuentaSueldo(int numeroCuenta, int Cbu, String titular, int descubierto) {
		super(numeroCuenta, Cbu, titular);

		this.descubierto = descubierto;
		
	}

	//private double numeroCuenta;
	//private int cbu;
	//private String numeroTitular;
	

	public int getDescubierto() {
		return descubierto;
	}

	public void setDescubierto(int descubierto) {
		this.descubierto = descubierto;
	}
	
	
	


}
