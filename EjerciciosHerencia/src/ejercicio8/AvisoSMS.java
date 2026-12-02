package ejercicio8;

public class AvisoSMS extends Aviso {

	public AvisoSMS(String destinatario, String mensaje) {
		super(destinatario, mensaje);
	}
	
	@Override
	public String generarTexto() {
		if(this.getMensaje().length()>30) {
			return "El mensaje: "+this.getMensaje().substring(0, 30)+" tiene como destinatario: "+ this.getDestinatario();
		}
		return "El mensaje: "+this.getMensaje()+" tiene como destinatario: "+ this.getDestinatario();
	}
}
