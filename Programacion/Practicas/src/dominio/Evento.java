package dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;

public class Evento {
	//atributos
	private String nombre, descripcion, ubicacion;
	private LocalDate fecha;
	private LocalTime hora;
	private int duracion;
	private Categoria categoria;
	private Organizador organizador;
	private HashSet<Usuario> asistente;
	//constructor
	public Evento(String nombre, String descripcion, LocalDate fecha, LocalTime hora, 
            int duracion, String ubicacion, Categoria categoria, Organizador organizador) {
	  this.nombre = nombre;
	  this.descripcion = descripcion;
	  this.fecha = fecha;
	  this.hora = hora; 
	  this.duracion = duracion;
	  this.ubicacion = ubicacion;
	  this.categoria = categoria;
	  this.organizador = organizador;
	  
	  this.asistente = new HashSet<>(); 
	}
	
	//setters y getters

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public LocalTime getHora() {
		return hora;
	}

	public void setHora(LocalTime hora) {
		this.hora = hora;
	}

	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Organizador getOrganizador() {
		return organizador;
	}

	public void setOrganizador(Organizador organizador) {
		this.organizador = organizador;
	}

	public HashSet<Usuario> getAsistente() {
		return asistente;
	}

	public void setAsistente(HashSet<Usuario> asistente) {
		this.asistente = asistente;
	}
	
	//toString por si se llama
	@Override
	public String toString() {
		return "Evento [nombre=" + nombre + ", descripcion=" + descripcion + ", ubicacion=" + ubicacion + ", fecha="
				+ fecha + ", hora=" + hora + ", duracion=" + duracion + ", categoria=" + categoria + ", organizador="
				+ organizador + ", asistente=" + asistente + "]";
	}
	
	
	
	
}
