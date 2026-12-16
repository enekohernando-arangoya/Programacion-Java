package ej02inter;

public class Articulo implements Facturable {
	public String descipcion ="";
	public double precio = 0;
	public int unidades = 0;
	
	public Articulo(String descipcion, double precio, int unidades) {
		super();
		this.descipcion = descipcion;
		this.precio = precio;
		this.unidades = unidades;
	}

	@Override
	public String getDescripcion() {
		
		return this.descipcion;
	}

	@Override
	public double caclularImporte() {
		return this.precio*this.unidades;
	}
	@Override
	public String toString() {
		return this.unidades+" "+this.descipcion+ " a " + this.caclularImporte() +"€";
	}
}
