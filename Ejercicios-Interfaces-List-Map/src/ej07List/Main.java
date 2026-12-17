package ej07List;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		List<Material> materiales = new ArrayList<>();
		materiales.add(new Material("A01",5));
		materiales.add(new Material("A02",1));
		materiales.add(new Material("A03",0));
		
	}
	public static Material buscarMateriales(List<Material> lista, String codigo) {
		for (Material material : lista) {
			if(material.getCodigo().toLowerCase().equals(codigo.toLowerCase())) return material;
			
		}
		return null;
	}
	
	public static int totalUnidades(List<Material> materiales) {
		int total = 0;
		/*for (int i = 0; i < materiales.size(); i++) {
			total += materiales.get(i).getUnidades();
		}*/
		for (Material material : materiales) {
			total += material.getUnidades();
		}
		return total;
	}
	public static List<Material> bajoMinimo(List<Material> materiales, int minimo){
		List<Material> materialesminimos = new ArrayList<Material>();
		for (Material material : materialesminimos) {
			if(material.getUnidades()<minimo) materialesminimos.add(material);
		}
		
		return materialesminimos;
	}
}
