package ej02inter;

public class Main {
	public static void main(String[] args) {
		Articulo a = new Articulo("libro", 18, 2);
		Reparacion r = new Reparacion("PSP", 10, 3);
		System.out.println("total: "+ sumarImportes(a, r) +"€");
	}
	public static void mostrarConcepto(Facturable concepto){
		System.out.println("La descripcion del concepto: "+concepto.getDescripcion()+", el importe: "+concepto.caclularImporte()+"€");
	}
	public static double sumarImportes(Facturable primero, Facturable segundo) {
		return primero.caclularImporte()+segundo.caclularImporte();
	}
}
