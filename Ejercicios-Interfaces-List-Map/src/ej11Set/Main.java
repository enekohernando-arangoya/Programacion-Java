package ej11Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
	/*En un curso de 10 sesiones se han registrado las asistencias de una persona los días 1, 2, 4, 4, 7, 9 y 9. Almacénalos en un Set<Integer>.
• Implementa diasAusentes(Set<Integer> presentes, int totalDias): 
devuelve un conjunto con los números de las sesiones a las que faltó.
• Implementa porcentajeAsistencia(Set<Integer> presentes, int totalDias), 
que devuelva un double. Supón que los números de día son válidos y que totalDias es mayor que 0.
• Prueba el resultado recorriendo los días del 1 al 10, sin depender del orden del HashSet.
Comprobación. Los*/
	public static void main(String[] args) {
		Set<Integer> asistencias = new HashSet<>(Arrays.asList(1,2,4,4,7,9,9));
		int totalDias= 10;
		Set<Integer> ausencias = diasAusentes(asistencias, totalDias);
		System.out.println(ausencias);
	}
	public static double porcentajeAsistencia(Set<Integer> presentes, int totalDias) {
		return (double) (presentes.size()/totalDias*100);
	}
	public static Set<Integer> diasAusentes(Set<Integer> presentes, int totalDias){
		Set<Integer> ausencias = new HashSet<Integer>();
		for (int i = 1; i <= totalDias; i++) {
			if(!presentes.contains(i)) {
				ausencias.add(i);
			}
		}
		return ausencias;
	}

}
