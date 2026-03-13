package Modelo;


public class Batalla {
	
	private EquipoCombate equipo1;
	private EquipoCombate equipo2;
	private boolean fin;
	public Batalla(EquipoCombate equipo1, EquipoCombate equipo2, boolean fin) {
		super();
		this.equipo1 = equipo1;
		this.equipo2 = equipo2;
		this.fin = fin;
	}
	public EquipoCombate getEquipo1() {
		return equipo1;
	}
	public void setEquipo1(EquipoCombate equipo1) {
		this.equipo1 = equipo1;
	}
	public EquipoCombate getEquipo2() {
		return equipo2;
	}
	public void setEquipo2(EquipoCombate equipo2) {
		this.equipo2 = equipo2;
	}
	public boolean isFin() {
		return fin;
	}
	public void setFin(boolean fin) {
		this.fin = fin;
	}
	@Override
	public String toString() {
		return "Batalla [equipo1=" + equipo1 + ", equipo2=" + equipo2 + ", fin=" + fin + "]";
	}

}
