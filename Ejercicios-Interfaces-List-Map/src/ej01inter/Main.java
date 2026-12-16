package ej01inter;

public class Main {
	public static void main(String[] args) {
		Lampara l = new Lampara();
		Ventilador v = new Ventilador();
		probarEquipo(v);
		probarEquipo(l);
		l.encender();
		v.encender();
		probarEquipo(v);
		probarEquipo(l);
	}
	public static void probarEquipo(Encendible equipo) {
		System.out.println("El equipo esta:" + equipo.estaEncendido());
	}
}
