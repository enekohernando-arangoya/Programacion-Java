package ej07List;

public class Material {
	private String codigo = "";
	private int unidades = 0;
	public Material() {	}
	public Material(String codigo, int unidades) {
		super();
		this.codigo = codigo;
		this.unidades = unidades;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public int getUnidades() {
		return unidades;
	}
	public void setUnidades(int unidades) {
		this.unidades = unidades;
	}
	@Override
	public String toString() {
		return "Material [codigo=" + codigo + ", unidades=" + unidades + "]";
	}
	@Override
	public boolean equals(Object obj) {
		if(obj == null || !(obj instanceof Material) ) return false;
		Material mat = (Material) obj;
		return this.getCodigo().equals(mat.getCodigo());
	}
	
	
}
