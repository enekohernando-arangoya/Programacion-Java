package ejercicio8;

public class AvisoAPP extends Aviso {
	private String seleccion = "";
	public AvisoAPP(String destinatario, String mensaje, String seleccionCons) {
		super(destinatario, mensaje);
		this.seleccion = seleccionCons;
	}
	
	@Override
	public String generarTexto() {
		return super.generarTexto() + ", con la seleccion: "+seleccion;
	}

}
