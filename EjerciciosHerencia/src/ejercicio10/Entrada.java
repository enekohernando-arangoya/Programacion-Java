package ejercicio10;

public class Entrada {
	private int codigo;
	private Asistente asistente;
	private EstadoEntrada entrada = EstadoEntrada.EMITIDA;
	
	public Entrada(int codigo, Asistente asistente, EstadoEntrada entrada) {
		super();
		this.codigo = codigo;
		this.asistente = asistente;
		this.entrada = entrada;
	}

	public Asistente getAsistente() {
		return asistente;
	}

	public void setAsistente(Asistente asistente) {
		this.asistente = asistente;
	}

	public EstadoEntrada getEntrada() {
		return entrada;
	}

	public void setEntrada(EstadoEntrada entrada) {
		this.entrada = entrada;
	}

	public int getCodigo() {
		return codigo;
	}
	
	public int calcularPrecio() {
		return 0;
	}
	
	public void validarAcceso(){
		switch (this.entrada) {
		case EstadoEntrada.EMITIDA:
			this.entrada = EstadoEntrada.VALIDADA;
			break;
		default:
			break;
		}
	}
	
	public void anular() {
		if(this.entrada.equals(EstadoEntrada.EMITIDA)) {
			this.entrada=EstadoEntrada.ANULADA;
		}
	}
}
