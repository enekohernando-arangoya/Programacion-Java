package ej10Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/*Implementa comunes(Set<String> a, Set<String> b): devuelve un nuevo Set<String> con los nombres presentes en ambos conjuntos.
• Implementa soloEnPrimero(Set<String> a, Set<String> b): devuelve un nuevo conjunto con los nombres presentes en A pero no en B.
• Resuélvelo con recorridos y contains, sin utilizar retainAll ni modificar los conjuntos originales.
Comprobación. Comunes: {June, Miren}. Solo en el primer club: {Ana, Oier}. El orden no importa.
*/
public class Main {
	public static void main(String[] args) {
		
		//Set<String> A = new HashSet<>();
		Set<String> A = Set.of("Ana","Oier","Miren","June");
		Set<String> B = new HashSet<>(Arrays.asList("June", "Miren", "Unai"));
		Set<String> C = comunes(A,B);
		Set<String> D = soloEnPrimero(A, B);
		
	}
	public static Set<String> comunes(Set<String> a, Set<String> b){
		Set<String> C = new HashSet<>();
		C.addAll(a);
		C.addAll(b);
		return C;
	}
	public static Set<String> soloEnPrimero(Set<String> a, Set<String> b){
		Set<String> c = new HashSet<>();
		for (String string : a) {
			if(!b.contains(string)) {
				c.add(string);
			}
		}
		return c;
	}
}
