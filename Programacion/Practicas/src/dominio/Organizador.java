package dominio;

import java.time.LocalDate;
import java.time.LocalTime;

public class Organizador extends Usuario{
	//atributos
	private String telefono;
	
	//constructor
	public Organizador(String nombre, String correo, String contrasenia, String telefono) {
		super(nombre, correo, contrasenia);
		this.telefono = telefono;
	}
	//set y get de telefono
	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	//creamos un metodo Organizar Evento	
	public Evento organizarEvento(String nombreEvento, String descripcion, LocalDate fecha, 
			LocalTime hora, int duracion, String ubicacion, Categoria categoria) {
		Evento eventoNuevo= new Evento(nombreEvento, descripcion, fecha, hora, duracion, ubicacion, categoria, this);
		
		System.out.println("Se ha creado el evento "+ nombreEvento+" de forma exitosa");
		
		return eventoNuevo;
		
	}

	@Override
	public String toString() {
		return "Organizador [telefono=" + telefono + "]";
	}
	
	
	
}
