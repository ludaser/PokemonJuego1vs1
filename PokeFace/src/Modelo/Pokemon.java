package Modelo;


import java.util.ArrayList;

public class Pokemon {
	private String nombre;
	private int vida;
	private int vidaMaxima;
	private int ataque;
	private int defensa;
	private int velocidad;
	ArrayList<Movimiento> movimientos;
	private Tipo tipo1;
	private Tipo tipo2;
	private String gifFrontal;
	private String imagen;
	private String gifMejorado;
	private boolean debilitado = false;
 //??¿?¿¿?   private String gifEspalda;
	
	
	public Pokemon(String nombre, int vida, int ataque, int defensa, int velocidad, ArrayList<Movimiento> movimientos, Tipo tipo1, Tipo tipo2, String gifFrontal, String imagen, String gifMejorado, int vidaMaxima) {
		super();
		this.nombre = nombre;
		this.vida = vida;
		this.ataque = ataque;
		this.defensa = defensa;
		this.velocidad = velocidad;
		this.movimientos = movimientos;
		this.tipo1 = tipo1;
		this.tipo2 = tipo2;
		this.gifFrontal = gifFrontal;
		this.imagen = imagen;
		this.gifMejorado = gifMejorado;
		this.vidaMaxima = vida;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public int getVida() {
		return vida;
	}


	public void setVida(int vida) {
		this.vida = vida;
	}


	public int getAtaque() {
		return ataque;
	}


	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}


	public int getDefensa() {
		return defensa;
	}


	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}


	public int getVelocidad() {
		return velocidad;
	}


	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}


	public ArrayList<Movimiento> getMovimientos() {
		return movimientos;
	}


	public void setMovimientos(ArrayList<Movimiento> movimientos) {
		this.movimientos = movimientos;
	}


	public Tipo getTipo1() {
		return tipo1;
	}


	public void setTipo1(Tipo tipo1) {
		this.tipo1 = tipo1;
	}


	public Tipo getTipo2() {
		return tipo2;
	}


	public void setTipo2(Tipo tipo2) {
		this.tipo2 = tipo2;
	}

	
	
	

	public String getGifFrontal() {
		return gifFrontal;
	}


	public void setGifFrontal(String gifFrontal) {
		this.gifFrontal = gifFrontal;
	}
	
	public String getImagen() {
		return imagen;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	

	public String getGifMejorado() {
		return gifMejorado;
	}


	public void setGifMejorado(String gifMejorado) {
		this.gifMejorado = gifMejorado;
	}

	public int getVidaMaxima() {
		return vidaMaxima;
	}
	public void setVidaMaxima(int vidaMaxima) {
		this.vidaMaxima = vidaMaxima;
	}
	
	public boolean isDebilitado() {
	    return debilitado;
	}

	public void setDebilitado(boolean debilitado) {
	    this.debilitado = debilitado;
	}

	@Override
	public String toString() {
		return "Pokemon [nombre=" + nombre + ", vida=" + vida + ", ataque=" + ataque + ", defensa=" + defensa
				+ ", velocidad=" + velocidad + ", movimientos=" + movimientos + ", tipos=" + tipo1 + ". "  + tipo2+"]";
	}
	
	public void atacar(Pokemon atacante, Pokemon defensor, Movimiento mov) {

	    int acierta = (int) (Math.random() * 100);

	    if (acierta > mov.getPrecision()) {
	        System.out.println(atacante.getNombre() + " usó " + mov.getNombre() + " pero falló.");
	        return;
	    }

	    double efectividad = Efectividad.calcular(mov.getTipo(),defensor.getTipo1());
 
	    double danioBase = mov.getDaño();
	    double danioTotal = danioBase * efectividad;

	    defensor.setVida(defensor.getVida() - (int) danioTotal);

	    System.out.println(
	        atacante.getNombre() + " usó " + mov.getNombre() + " y hizo " + danioTotal + " de daño a " + defensor.getNombre()
	    );
	}
	
	
	
	

	

}
