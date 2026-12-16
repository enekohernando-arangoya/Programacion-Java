package ej05List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
	/*• Crea una List<String> con «Repasar», «Practicar» y «Entregar». Añade «Leer» al final e inserta «Corregir» en la posición 1.
• Elimina la tarea «Practicar». Recorre la lista con un for tradicional e imprime el índice y el texto de cada tarea.
• Implementa buscarTarea(List<String> tareas, String texto), que devuelva el índice de la primera coincidencia o -1 si no existe.
• Comprueba también el tamaño de la lista y qué devuelve la búsqueda de una tarea inexistente.
Comprobación. Orden final: [Repasar, Corregir, Entregar, Leer]. «Entregar» está en el índice 2.*/
	public static void main(String[] args) {
		List<String> tareas = new ArrayList<>();
		tareas.add("Repasar");
		tareas.add("Practicar");
		tareas.add("Practicar");
		tareas.add("Entrenar");
		System.out.println(tareas);
		tareas.add("Leer");
		System.out.println(tareas);
		tareas.add(0, "corregir");
		System.out.println(tareas);
		tareas.add("Practicar");
		while(tareas.indexOf("Practicar")!=-1) {
			tareas.remove("Practicar");
		}
		for (int i = 0; i < tareas.size(); i++) {
			System.out.println("Posicion: "+ (i+1) + " objeto: "+tareas.get(i));
		}
		System.out.println(tareas);
	}
}
