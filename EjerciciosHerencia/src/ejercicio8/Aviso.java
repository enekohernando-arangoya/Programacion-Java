package ejercicio8;

public class Aviso {
	private String destinatario = "";
	private String mensaje = "";
	
	/** Constructor para crear el aviso.
	 * @param destinatario Destinatario del mensaje
	 * @param mensaje Mensaje del aviso
	 */
	public Aviso(String destinatario, String mensaje) {
		this.destinatario = destinatario;
		this.mensaje = mensaje;
	}
	
	/** 
	 * @return Devuelve un texto con toda la información del aviso.
	 */
	public String generarTexto() {
		return "El mensaje: "+this.getMensaje()+" tiene como destinatario: "+ this.getDestinatario();
	}

	public String getMensaje() {
		return mensaje;
	}

	public String getDestinatario() {
		return destinatario;
	}
	
}
