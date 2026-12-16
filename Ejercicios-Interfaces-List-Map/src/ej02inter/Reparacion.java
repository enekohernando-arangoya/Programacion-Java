package ej02inter;

public class Reparacion implements Facturable {
	public String descripcion = "";
	public double tarifa = 0;
	public double horas = 0;
	
	public Reparacion(String descripcion, double tarifa, double horas) {
		super();
		this.descripcion = descripcion;
		this.tarifa = tarifa;
		this.horas = horas;
	}

	@Override
	public String getDescripcion() {
		return this.descripcion;
	}

	@Override
	public double caclularImporte() {
		return this.tarifa*this.horas;
	}
	@Override
	public String toString() {
		return super.toString();
	}
}
