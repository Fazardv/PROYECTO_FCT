package servicio;

import java.util.Scanner;

import dominio.Organizador;
import persistencia.OrganizadorDao;
import util.Util;

public class OrganizadorServicio implements IOrganizadorServicio{
	private final Scanner sc;
	private OrganizadorDao organizadorDao;
	
	public OrganizadorServicio(Scanner sc) {
		this.sc = sc;
		this.organizadorDao = new OrganizadorDao();
	}

	@Override
	public Organizador hacerLogin() {
		//pedimos datos para hacer el login
		String nombre= Util.pedirString(sc, "¿como se llama usted?");
		String contraseña= Util.pedirString(sc, "¿Y la contraseña?");
		//si los datos no estan puestos le avisamos que no debe haber parametros
		while(nombre.isEmpty()||contraseña.isEmpty()) {//usamos un while para que si o si ponga parametros
			System.out.println("ningun parametro puede estar vacio");
			nombre=Util.pedirString(sc, "ingrese su nombre");
			contraseña=Util.pedirString(sc, "ingrese su contraseña");
		}
		//si pasa lo anterior, usamos el metodo organizadorDao para verificar si existe o no actualmente
		Organizador organizador=organizadorDao.login(nombre, contraseña);
		if(organizador==null) {//si no hay organizador
			System.out.println("la contraseña es incorrecta");//le decimos que la contraseña es incorrecta(conforme al metodo que está en organizadorDao)
		}else {//y si si, pues avisamos que se ha iniciado correctamente
			System.out.println("inicio de sesion correcta");
		}
		return organizador;
	}

	@Override
	public void registrarOrganizador() {
		//pedimos los datos para el registro
		String nombre= Util.pedirString(sc, "¿Como se llama usted?");
		String correo= Util.pedirString(sc, "¿Cual es tu correo?");
		String contraseña= Util.pedirString(sc, "¿Cual es tu contraseña?");
		String telefono=Util.pedirString(sc, "¿Cual es tu numero?");
		//si hay datos vacios avisamos que no se puede
		if(nombre.isEmpty()||contraseña.isEmpty()||correo.isEmpty()||telefono.isEmpty()) {
			System.out.println("Error: ningun parametro tiene que estar vacio");
			return;//retornamos
		}
		//una ves teniendo los datos creamos un nuevo organizador y lo guardamos 
		Organizador organizador = new Organizador(nombre, correo, contraseña, telefono);    
		Boolean respuesta= organizadorDao.registrar(organizador);//verificamos con el metodo de organizadorDao y dentro de este tambien lo guarda
		if(respuesta) {//si es true se avisa
			System.out.println("Se ha registrado correctamente");
		}else {//si es false tmb se avisa
			System.out.println("Error: Ese usuario ya se encuentra registrado");
		}
	}

	
	

}
