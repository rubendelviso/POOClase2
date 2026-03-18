package ar.com.unpaz.model;

public class Persona {
	
	private String Apellido;
	private String nombre;
	private double Saldo;
	
	public Persona (String Nombre,String Apellido, double saldo) {
		
		this.Apellido = Apellido;
		this.nombre = Nombre;
		this.Saldo = saldo;
		
		
		
	}
	
	public Persona (String Nombre,String Apellido) {
		
		this.Apellido = Apellido;
		this.nombre = Nombre;
		
		
		
		
	}
	public Persona () {
		
		
		
		
	}//De esta forma creamos trees tipos de constructores "personalizados", que al momento de invocarlos tendremos que decidir cual es el adecuado
	//
	
	
	//---------------------------------------------------------------------

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSaldo() {
		return Saldo;
	}

	public void setSaldo(double saldo) {
		Saldo = saldo;
	}

}
