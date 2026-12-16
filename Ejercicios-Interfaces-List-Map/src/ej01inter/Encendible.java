package ej01inter;

public interface Encendible {
	/*01. Encender y apagar equipos
	Interfaz, implementación y estado
	• Define la interfaz Encendible con los métodos encender(), apagar() y estaEncendido(), que devuelve un boolean.
	• Crea Lampara y Ventilador. Ambas implementan Encendible y guardan su estado; empiezan apagadas.
	• Escribe probarEquipo(Encendible equipo): muestra el estado antes, durante y después de encender y apagar.
	• Desde main, prueba el método con una lámpara y un ventilador. No preguntes qué clase recibe el método.
	Comprobación. Ambos equipos comienzan con false, pasan a true y terminan de nuevo con false.*/
	
	public void encender();
	public void apagar();
	public boolean estaEncendido();
}
