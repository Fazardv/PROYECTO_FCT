package servicio;

import java.util.Scanner;

import dominio.Categoria;
import persistencia.CategoriaDao;

public class CategoriaServicio  implements ICategoriaServicio{
	private final Scanner sc;
	private CategoriaDao categoriaDao;
	
	public CategoriaServicio(Scanner sc) {
		this.sc = sc;
		this.categoriaDao = new CategoriaDao();
	}
	
	@Override
	public Categoria buscarCategoria() {
        Categoria buscado=null; //cremoas un lugar donde guardar la categoria
        do {
        	//Primero mostramos las categorias disponible para seleccionarlos
            System.out.println("mostrando las categorias disponibles");
            int contador=1; //contador 
            for(Categoria categoria: categoriaDao.obtenerCategorias().values()) { //un foreach de categoria para recorrer las categorias dentro de categoriadao
            	//usando el metodo de obtenercategorias y que solo nos deje la clave (de clave-valor) pq es un hashmap
                System.out.println(contador+ ": "+categoria);//mostrarlo
                contador++;
                }
            
            //ahora pedimos la categoria que deseemos 
            System.out.println("Cual categoria quieres escoger:");
            String nombreEvento=sc.nextLine(); 
            //usamos el metodo de categoriaDao para buscar segun el nombre especifico y guardarlo en la categoria antes creada
            buscado = categoriaDao.obtenerCategoria(nombreEvento);
            
            //si se ha encontrado algo(osea no null :v) se dice que se ha encontrado, damos el nombre
            if (buscado != null) {
                System.out.println("Categoría encontrada: " + buscado.getNombre());
                //si no se encuentra ninguno avisamos
            } else {
                System.out.println("Esta categoria no existe -- intente denuevo");
            }
            //y bueno, si sigue siendo null(osea el metodo ObtenerCategoria no ha encontrada nada) repetimos con el do/While
        }while(buscado==null);
        //si se ha encontrado algo, se sale del do/while y retornamos la catogoria buscada
        return buscado;
    }
}
