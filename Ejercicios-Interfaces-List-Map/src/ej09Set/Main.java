package ej09Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) {
		/*Crea un Set<String> e intenta añadir, en este orden: «Ane», «Iker», «Ane», «Nora», «Iker», «Leire».
• Muestra si cada llamada a add ha insertado realmente un elemento, y cuántos participantes distintos hay al final.
• Comprueba si «Nora» está inscrita; elimínala y vuelve a comprobarlo.
• Recorre el conjunto e imprime sus participantes. Explica por qué el orden de salida puede variar.*/
		Set<String> set = new HashSet<>();
		set.add("Ane");
		System.out.println(set);
		set.add("Iker");
		System.out.println(set);
		set.add("Nora");
		System.out.println(set);
		set.add("Iker");
		System.out.println(set);
		set.add("Leire");
		System.out.println(set);
		//set.addAll(Arrays.asList("Ane","Iker","Ane","Nora","Iker","Leire"));
		if(set.contains("Nora")) set.remove("Nora");
		System.out.println(set);
		
	}

}
