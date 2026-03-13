package Modelo;


import java.util.ArrayList;

public class Entrenador {
	private String nombre;
	private String foto;
	ArrayList<Pokemon> pokemons;
	public Entrenador(String nombre, String foto, ArrayList<Pokemon> pokemons) {
		super();
		this.nombre = nombre;
		this.foto = foto;
		this.pokemons = pokemons;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getFoto() {
		return foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	public ArrayList<Pokemon> getPokemons() {
		return pokemons;
	}
	public void setPokemons(ArrayList<Pokemon> pokemons) {
		this.pokemons = pokemons;
	}
	@Override
	public String toString() {
		return "Entrenador [nombre=" + nombre + ", pokemons=" + pokemons + "]";
	}
}
