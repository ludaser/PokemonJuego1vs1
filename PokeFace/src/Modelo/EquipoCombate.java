package Modelo;


public class EquipoCombate {
	
	private Entrenador entrenador;
	private Pokemon activo1;
	private Pokemon activo2;
	public EquipoCombate(Entrenador entrenador, Pokemon activo1, Pokemon activo2) {
		super();
		this.entrenador = entrenador;
		this.activo1 = activo1;
		this.activo2 = activo2;
	}
	public Entrenador getEntrenador() {
		return entrenador;
	}
	public void setEntrenador(Entrenador entrenador) {
		this.entrenador = entrenador;
	}
	public Pokemon getActivo1() {
		return activo1;
	}
	public void setActivo1(Pokemon activo1) {
		this.activo1 = activo1;
	}
	public Pokemon getActivo2() {
		return activo2;
	}
	public void setActivo2(Pokemon activo2) {
		this.activo2 = activo2;
	}
	@Override
	public String toString() {
		return "EquipoCombate [entrenador=" + entrenador + ", activo1=" + activo1 + ", activo2=" + activo2 + "]";
	}
	

}
