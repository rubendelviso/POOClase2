package ar.com.unpaz.model;

public class Cuenta extends Persona {
	private double numeroCuenta;
	private int cbu;
	private String titular;
	
	public int getCbu() {
		return cbu;
	}

	public void setCbu(int cbu) {
		this.cbu = cbu;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	
	
	
	public double getNumeroCuenta() {
		return numeroCuenta;
	}
	
	public Cuenta (int numeroCuenta,int Cbu,String titular) {
		this.numeroCuenta= numeroCuenta;
		this.titular = titular;
		this.cbu = Cbu;
		}
	
}
