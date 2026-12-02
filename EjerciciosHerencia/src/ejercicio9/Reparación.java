package ejercicio9;

public class Reparación {
	private int codigo=0;
	private EstadoReparacion estado = EstadoReparacion.RECIBIDO;
	 
	/** Constructor para cada reparación
	 * @param codigo Codigo de la reparación
	 * @param estado Estado en la que se encuentra la reparación
	 */
	public Reparación(int codigo, EstadoReparacion estado) {
		super();
		this.codigo = codigo;
		this.estado = estado;
	}
	
	public int getCodigo() {
		return codigo;
	}

	public EstadoReparacion getEstado() {
		return estado;
	}
	

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public void setEstado(EstadoReparacion estado) {
		this.estado = estado;
	}

	/** Funcion para avanzar estado (sigue el orden del Enum original)
	 * @return True si no ha habido problema, False si hubo problema.
	 */
	public boolean avanzarEstado(){
		switch (this.getEstado()) {
			case EstadoReparacion.RECIBIDO:
				this.setEstado(EstadoReparacion.DIAGNOSTICANDO);
				return true;
			case EstadoReparacion.DIAGNOSTICANDO:
				this.setEstado(EstadoReparacion.REPARANDO);
				return true;
			case EstadoReparacion.REPARANDO:
				this.setEstado(EstadoReparacion.LISTO);
				return true;
			case EstadoReparacion.LISTO:
				this.setEstado(EstadoReparacion.ENTREGADO);
				return true;
			case EstadoReparacion.ENTREGADO:
				System.out.println("No se puede avanzar el estado puesto que ya esta entregado.");
				return false;
			default:
				break;
		}
		System.out.println("Error no se ha podido avanzar el estado");
		return false;
	}
	
	/** Metodo para ver el estado en texto mas natural o elaborado
	 * @return El texto elaborado.
	 */
	public String describirEstado() {
		switch (this.getEstado()) {
			case EstadoReparacion.RECIBIDO:
				return "La reparación ha sido recibida";
			case EstadoReparacion.DIAGNOSTICANDO:
				return "La reparación esta siendo diagnosticada";
			case EstadoReparacion.REPARANDO:
				return "La reparación esta siendo reparada";
			case EstadoReparacion.LISTO:
				return "La reparación esta lista y preparada para enviarse";
			case EstadoReparacion.ENTREGADO:
				return "La reparación ha sido entrgada";
			default:
				break;
		}
		
		return "¿No hay un estado?";
	}

	@Override
	public String toString() {
		return "Reparación [codigo=" + codigo + ", estado=" + describirEstado()+ "]";
	}
	
	
}
