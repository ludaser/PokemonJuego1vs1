package Modelo;


public class Movimiento {
	private String nombre;
	private int daño;
	private int pp;
	private int precision;
	private Tipo tipo;
	//private int numMovs?
	public Movimiento(String nombre, int daño, int pp, int precision, Tipo tipo) {
		super();
		this.nombre = nombre;
		this.daño = daño;
		this.pp = pp;
		this.precision = precision;
		this.tipo = tipo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getDaño() {
		return daño;
	}
	public void setDaño(int daño) {
		this.daño = daño;
	}
	public int getPp() {
		return pp;
	}
	public void setPp(int pp) {
		this.pp = pp;
	}
	public int getPrecision() {
		return precision;
	}
	public void setPrecision(int precision) {
		this.precision = precision;
	}
	public Tipo getTipo() {
		return tipo;
	}
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}
	

	@Override
	public String toString() {
		return "Movimiento [nombre=" + nombre + ", daño=" + daño + ", pp=" + pp + ", precision=" + precision + ", tipo="
				+ tipo+ "]";
	}
	
	
	public void crearMovimientos() {
	
	}
	
	
}
