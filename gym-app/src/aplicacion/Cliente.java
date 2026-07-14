package aplicacion;

public class Cliente {
	
	private String nombre,telefono;
	private int edad,id;
	
	public Cliente(int id, String nombre, int edad, String telefono) {
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
		this.telefono = telefono;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
}
