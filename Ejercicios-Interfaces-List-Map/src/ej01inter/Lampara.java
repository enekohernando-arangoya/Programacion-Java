package ej01inter;

public class Lampara implements Encendible{
	public boolean estado = false;
	public Lampara() {}
		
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
