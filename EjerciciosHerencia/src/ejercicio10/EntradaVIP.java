package ejercicio10;

public class EntradaVIP extends Entrada {
	private int precio = 45;
	public EntradaVIP(int codigo, Asistente asistente, EstadoEntrada entrada) {
		super(codigo, asistente, entrada);
	}
	
	public int getPrecio() {
		return precio;
	}

	@Override
	public int calcularPrecio() {
		return this.getPrecio();
	}
}
