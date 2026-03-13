package Modelo;


import java.util.ArrayList;

public class Tipo {
	private String nombre;
	private ArrayList<Efectividad> calculo;
	// , ArrayList<Efectividad> calculo esto lo he quitado del constructor
	public Tipo(String nombre) {
		super();
		this.nombre = nombre;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public ArrayList<Efectividad> getCalculo() {
		return calculo;
	}
	public void setCalculo(ArrayList<Efectividad> calculo) {
		this.calculo = calculo;
	}
	@Override
	public String toString() {
		return nombre;
	}
}
