package ejercicio10;

public class EntradaGeneral extends Entrada {
	private int precio = 25;
	
	public EntradaGeneral(int codigo, Asistente asistente, EstadoEntrada entrada) {
		super(codigo, asistente, entrada);
	}
	
	public int getPrecio() {
		return precio;
	}

	@Override
	public int calcularPrecio() {
		return this.precio;
	}
}
