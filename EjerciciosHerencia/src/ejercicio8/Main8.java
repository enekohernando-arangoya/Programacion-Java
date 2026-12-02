package ejercicio8;

public class Main8 {
	public static void main(String[] args) {
		Aviso[] avisos = {new AvisoEmail("Eneko", "Dimision", "Eneko Dimite"),
						 new AvisoSMS("Unai", "Nuevo profesor."),
						 new AvisoAPP("Jose", "Danos mas practicas", "Arangoya.net")
						 /*Aqui las otras 2*/};
		
		
		for (Aviso aviso2 : avisos) {
			//Recorremos el array 1 a 1.
			System.out.println(aviso2.generarTexto());
		}
					
		
		
	}
}
