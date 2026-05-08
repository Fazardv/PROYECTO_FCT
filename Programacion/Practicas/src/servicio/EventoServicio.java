package servicio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Scanner;
import util.Util;
import dominio.Categoria;
import dominio.Evento;
import dominio.Organizador;
import dominio.Usuario;
import persistencia.CategoriaDao;
import persistencia.EventoDao;

public class EventoServicio implements IEventoServicio{
	private final Scanner sc;
	private EventoDao eventoDao;
	private CategoriaDao categoriaDao;
	private CategoriaServicio categoriaServicio;
	
	public EventoServicio(Scanner sc) {
		this.sc = sc;
		this.eventoDao = new EventoDao();
		this.categoriaDao = new CategoriaDao();
		this.categoriaServicio = new CategoriaServicio(sc);
	}
	
	
	@Override
	public void mostrarEventos() { //hacemos un forEach para recorrer los eventos guardados  en eventoDao y solo pillar la clave(de clave valor del hashmap)
		for(Evento evento: eventoDao.obtenerEventos().values()) {
			System.out.println(evento);//y mostrar los eventos
		}
	}

	@Override
	public void mostrarEventosUsuario(Usuario usuario) {
		boolean inscrito=false;
		for(Evento evento: eventoDao.obtenerEventos().values()) {//aqui lo mismo que arriba
			HashSet<Usuario> listaAsistentes = evento.getAsistente();//y finalmente guardamos una lista de usuarios sacandolo del evento en ese momento del for
			
			if(listaAsistentes.contains(usuario)) { //si en la lista de asistentes se encuentra el usuario
				System.out.println("Inscrito en: "+evento.getNombre()); //decimos el nombre del evento en el que está
				inscrito=true;//cambiamos a true para verificar que está inscrito
			}
		}
			if(!inscrito) {//si no se a encontrado ningun evento(osea false)
				System.out.println("No está inscrito en ningun evento");//y si no está inscrito en ninguno, le avisamos
			}
		
	}
	
	@Override
	public void inscribirUsuario(Usuario usuario) {
		//pedimos un evento al cual inscribirse usando el metodo de util 
		String nombreEvento = Util.pedirString(sc, "Diga a que evento quiere inscribirse");
		//usar el metodo de eventoDao para obtener un hasmap de eventos y guardar el evento segun el nombre(.get(nombreEvento))
		Evento evento = eventoDao.obtenerEventos().get(nombreEvento);
		//si se ha encontrado un evento(evento!=null) 
		if(evento!=null) {
			//usamoe el metodo de usuarioDominio para escribir a un evento al usuario Dominio
			usuario.inscribirEvento(evento);
			//le avisamos que se ha inscrito
			System.out.println("se ha inscrito con Exito ^u^");
		}else {
			//avisamos que el evento que nos ha dado no existe
			System.out.println("Error: El evento '"+ nombreEvento+"' no existe.");
		}
	}

	@Override 
	public void cancelarInscripcion(Usuario usuario) {
		//hacemos exactamente lo mismo que lo de arriba
		String nombreEvento = Util.pedirString(sc, "Diga a que evento quiere inscribirse");
		Evento evento = eventoDao.obtenerEventos().get(nombreEvento);
		if(evento!=null) {
			//cambiando solamente inscrbirse a cancelarInscripcion de UsuarioDominio
			usuario.cancelarInscripcion(evento);
			System.out.println("se ha cancelado con Exito");
		}else {
			System.out.println("Error: El evento '"+ nombreEvento+"' no existe.");
		}
	}

	@Override
	//mostrar eventos que ha hecho el organizador
	public void mostrarEventosOrganizador(Organizador organizador) {
		boolean creado=false;
		//recorremos con un forEach los eventos de eventoDao hashmap y solo devolvemos las claves
		for(Evento evento: eventoDao.obtenerEventos().values()) {
			//luego guardamos los organizadores usando el metodo de evento.getOrganizador
			Organizador OrgnizadorA = evento.getOrganizador();
			//si el organizador es igual al organizador dado
			if(OrgnizadorA.equals(organizador)){
				//avisamos los eventos en los que está inscrito
				System.out.println("Evento organizado: "+evento.getNombre());
			}
		}	//si no se a encontrado ningun evento(osea false)
			if(creado!=false) {
				System.out.println("No ha creado ningun evento");//le avisamos 
			}
		
	}

	@Override
	public void crearEvento(Organizador organizador) {
		//pedimos que inserte los datos para crear los eventos
		String nombreEvento= Util.pedirString(sc, "¿Cual es el nombre del evento?");
		String descripcion= Util.pedirString(sc, "¿Cual es la descripcion?");
		String fechaString= Util.pedirString(sc, "¿Cual será la fecha? (YYYY-MM-DD)");
		LocalDate fechaReal= LocalDate.parse(fechaString);
		String horaString= Util.pedirString(sc, "¿Cual será la hora?");
		LocalTime horaReal= LocalTime.parse(horaString);
		int duracion= Util.pedirNumeroEntero(sc, "cual será la duracion?(En horas)");
		String ubicacion = Util.pedirString(sc, "Donde se realizará el evento?");
		//usamos el metodo creado en Categoria servicio para pedir la categoria que quiera
		Categoria categoria = categoriaServicio.buscarCategoria();
		//guardamos el evento nuevo usando el metodo de organizador Dominio
		Evento nuevo=organizador.organizarEvento(nombreEvento, descripcion, fechaReal, horaReal, duracion, ubicacion, categoria);
		 
	}



}
