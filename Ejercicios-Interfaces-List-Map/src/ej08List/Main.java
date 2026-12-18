package ej08List;

import java.util.Arrays;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<Integer> temperaturas = Arrays.asList(18, 30, 31, 29, 34, 36, 20);
		System.out.println(contarValores(temperaturas, 10));
		
	}
	/** Funcion para calcular rachas en base a un limite
	 * @param datos Lista de datos a comparar
	 * @param limite Limite a superar
	 * @return Mayor racha registrada; 0 Si no hay.
	 */
	public static int rachaCalor(List<Integer> datos, int limite) {
		int rachaMax=0;
		int rachaActual=0;
		
		for (Integer integer : datos) {
			if(integer>limite) {
				rachaActual++;
			}else {
				if(rachaActual>rachaMax) {
					rachaMax = rachaActual;
				}
				rachaActual=0;
			}
		}
		
		return rachaMax;
	}
	public static int mayorSubida(List<Integer> datos) {
		int mayordif = 0;
		if(datos==null || datos.size()<2) return 0;
		
		for (int i = 1; i < datos.size(); i++) {			
			if(datos.get(i)>datos.get(i-1)) {
				if(mayordif<(datos.get(i)-datos.get(i-1))){
					mayordif = datos.get(i)-datos.get(i-1);
				}
			}
		}		
		return mayordif;
	}
	
	public static int contarValores(List<Integer> temperaturas, int maximo) {
		int contador  = 0;
		for (Integer integer : temperaturas) {
			if(integer>maximo)contador++;
		}
		return contador;
	}
}
