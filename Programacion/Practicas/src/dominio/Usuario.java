package dominio;

public class Usuario {
	//atributos
	private String nombre, correo, contrasenia;
	//constructor
	public Usuario(String nombre, String correo, String contrasenia) {
		this.nombre = nombre;
		this.correo = correo;
		this.contrasenia = contrasenia;
	}
	
	//setter y getter
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}
	
	public void inscribirEvento(Evento evento) {
		evento.getAsistente().add(this);
	}
	
	public void cancelarInscripcion(Evento evento) {
		evento.getAsistente().remove(this);
	}
	
	//por si se llama
	@Override
	public String toString() {
		return "Usuario [nombre=" + nombre + ", correo=" + correo + ", contrasenia=" + contrasenia + "]";
	}
	
	
}
