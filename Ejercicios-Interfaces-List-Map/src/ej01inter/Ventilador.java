package ej01inter;

public class Ventilador implements Encendible {
	public boolean estado = false;
	public Ventilador() {}
	
	@Override
	public void encender() {
		if(this.estado == false) this.estado = true;
		
	}

	@Override
	public void apagar() {
		if(this.estado == true) this.estado = false;
		
	}

	@Override
	public boolean estaEncendido() {
		
		/*if(this.estado == true) return true;
		return false;*/
		return this.estado;
	}

}
