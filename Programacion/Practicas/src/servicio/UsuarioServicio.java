package servicio;

import java.util.Scanner;
import dominio.Usuario;
import persistencia.UsuarioDao;
import util.Util;

public class UsuarioServicio implements IUsuarioServicio {

	private final Scanner sc;
	private UsuarioDao usuarioDao;

	public UsuarioServicio(Scanner sc) {
		this.sc = sc;
		this.usuarioDao = new UsuarioDao();
	}

	@Override
	public Usuario hacerLogin() {
		//usamos nuestro util para pedir nombre y contraseña
		String nombre = Util.pedirString(sc, "¿como se llama usted?");
		String contraseña = Util.pedirString(sc, "¿Y la contraseña?");
		
		//si los datos no estan puestos le avisamos que no debe haber parametros
		while(nombre.isEmpty()||contraseña.isEmpty()) {//usamos un while para que si o si ponga parametros
			System.out.println("ningun parametro puede estar vacio");
			nombre=Util.pedirString(sc, "ingrese su nombre");
			contraseña=Util.pedirString(sc, "ingrese su contraseña");
		}
		//y usamos el metodo de usuarioDao para verificar si existe o no actualmente
		Usuario usuario = usuarioDao.login(nombre, contraseña);
		if (usuario == null) { //si no hay usuario
			System.out.println("la contraseña es incorrecta"); //le decimos que la contraseña es incorrecta
		} else { //y si si, pues avisamos que se ha iniciado correctamente
			System.out.println("inicio de sesion correcta");
		}
		return usuario;
	}

	@Override
	public void registrarUsuario() {
		//pedimos los datos para registrarlo
		String nombre = Util.pedirString(sc, "¿Como se llama usted?");
		String correo = Util.pedirString(sc, "¿Cual es tu correo?");
		String contraseña = Util.pedirString(sc, "¿Cual es tu contraseá?");
		//comprobamos que ningun parametro esté vacio y si lo están avisamos que no se puede
		if (nombre.isEmpty() || contraseña.isEmpty() || correo.isEmpty()) {
			System.out.println("ningun parametro tiene que estar vacio");
			return; //retornamos
		}
		//una vez teniendo los datos creamos un nuevo usuario para guardarlo
		Usuario usuario = new Usuario(nombre, correo, contraseña);	
		//verificamos con el metodo de usuarioDao y dentro de este tambien lo guarda
		Boolean respuesta = usuarioDao.registrar(usuario);
		if (respuesta) { //si es true se avisa
			System.out.println("Se ha registrado correctamente");
		} else { //si es false tmb se avisa
			System.out.println("Error: Ese usuario ya se encuentra registrado");
		}
	}
}