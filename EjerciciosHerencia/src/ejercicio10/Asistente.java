package ejercicio10;

public class Asistente {
	private String nombre;
	private String documento;
	
	
	public Asistente(String nombre, String documento) {
		super();
		this.nombre = nombre;
		this.documento = documento;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	
	
}
