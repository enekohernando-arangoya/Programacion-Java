package ejercicio8;

public class AvisoEmail extends Aviso {
	private String asunto = "";
	public AvisoEmail(String destinatario, String mensaje, String asuntoCons) {
		super(destinatario, mensaje);
		this.asunto = asuntoCons;
	}
	
	@Override
	public String generarTexto() {
		return super.generarTexto() + ", con el asunto: "+asunto;
	}
	
}
