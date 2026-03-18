package ar.com.unpaz.model;

public class CajaAhorro extends Cuenta {
	
	
		// TODO Auto-generated constructor stub
	
	private int montoCaja;
	private int montoDolaresCaja;
	//private double numeroCuenta;
	//private int cbu;
	private int limiteDeCaja;
	
	
	public CajaAhorro(int numeroCuenta, int Cbu, String titular) {
		super(numeroCuenta, Cbu, titular);
		this.montoCaja = montoCaja;
		this.montoDolaresCaja = montoDolaresCaja;
		this.limiteDeCaja = limiteDeCaja ;
		
	}

	
	public int getMontoCaja() {
		return montoCaja;
	}
	public void setMontoCaja(int montoCaja) {
		this.montoCaja = montoCaja;
	}
	public int getMontoDolaresCaja() {
		return montoDolaresCaja;
	}
	public void setMontoDolaresCaja(int montoDolaresCaja) {
		this.montoDolaresCaja = montoDolaresCaja;
	}
	public int getLimiteDeCaja() {
		return limiteDeCaja;
	}
	public void setLimiteDeCaja(int limiteDeCaja) {
		this.limiteDeCaja = limiteDeCaja;
	}
	

}
