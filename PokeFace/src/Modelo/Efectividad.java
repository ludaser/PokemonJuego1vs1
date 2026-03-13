package Modelo;


public class Efectividad {
	
	private Tipo tipoDef;
	private int multi;
	
	public Efectividad(Tipo tipoDef, int multi) {
		super();
		this.tipoDef = tipoDef;
		this.multi = multi;
	}
	public Tipo getTipoDef() {
		return tipoDef;
	}
	public void setTipoDef(Tipo tipoDef) {
		this.tipoDef = tipoDef;
	}
	public int getMulti() {
		return multi;
	}
	public void setMulti(int multi) {
		this.multi = multi;
	}
	@Override
	public String toString() {
		return "Efectividad [tipoDef=" + tipoDef + ", multi=" + multi + "]";
	}
	
	public static double calcular(Tipo ataque, Tipo defensa) {

        String atk = ataque.getNombre();
        String def = defensa.getNombre();

        double multi = 1.0; //DAÑO BASE

        //FUEGO
	    if (atk.equals("FUEGO")) {
	        if (def.equals("PLANTA") || def.equals("HIELO")) multi =  2.0;
	        if (def.equals("AGUA") || def.equals("ROCA")) multi =  0.5;
	    }

	    //AGUA
	    else if (atk.equals("AGUA")) {
	        if (def.equals("FUEGO") || def.equals("ROCA") || def.equals("TIERRA")) multi =  2.0;
	        if (def.equals("PLANTA") || def.equals("ELÉCTRICO")) multi =  0.5;
	    }

	    //FANTASMA
	    else if (atk.equals("FANTASMA")) {
	        if (def.equals("NORMAL")) multi =  0.0;   //INMUNE
	        if (def.equals("FANTASMA") || def.equals("PSÍQUICO")) multi =  2.0;
	    }

	    //LUCHA
	    else if (atk.equals("LUCHA")) {
	        if (def.equals("NORMAL") || def.equals("ROCA") || def.equals("HIELO") || def.equals("SINIESTRO")) multi =  2.0;
	        if (def.equals("VOLADOR") || def.equals("PSÍQUICO")) multi =  0.5;
	    }

	    //PLANTA
	    else if (atk.equals("PLANTA")) {
	        if (def.equals("AGUA") || def.equals("ROCA") || def.equals("TIERRA")) multi =  2.0;
	        if (def.equals("FUEGO") || def.equals("PLANTA") || def.equals("VOLADOR")) multi =  0.5;
	    }

	    //ELÉCTRICO
	    else if (atk.equals("ELÉCTRICO")) {
	        if (def.equals("AGUA") || def.equals("VOLADOR")) multi =  2.0;
	        if (def.equals("PLANTA") || def.equals("ELÉCTRICO")) multi =  0.5;
	        if (def.equals("TIERRA")) multi =  0.0; // INMUNE
	    }

	    //HIELO
	    else if (atk.equals("HIELO")) {
	        if (def.equals("PLANTA") || def.equals("TIERRA") || def.equals("VOLADOR") || def.equals("DRAGÓN")) multi =  2.0;
	        if (def.equals("FUEGO") || def.equals("AGUA") || def.equals("HIERRO")) multi =  0.5;
	    }

	    //DRAGÓN
	    else if (atk.equals("DRAGÓN")) {
	        if (def.equals("DRAGÓN")) multi =  2.0;
	        if (def.equals("HIERRO")) multi =  0.5;
	    }

	    //ROCA
	    else if (atk.equals("ROCA")) {
	        if (def.equals("FUEGO") || def.equals("HIELO") || def.equals("VOLADOR")) multi = 2.0;
	        if (def.equals("LUCHA") || def.equals("TIERRA")) multi = 0.5;
	    }

        return multi;
    }

}
