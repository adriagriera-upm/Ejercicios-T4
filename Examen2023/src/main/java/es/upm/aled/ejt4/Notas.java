package es.upm.aled.ejt4;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet implementation class Notas
 */
@WebServlet("/notas")
public class Notas extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Notas() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    //No es exactamente el mismo método que en el examen ya que es a partir de la ruta y no el nombre del fichero
    public String getPlantilla(String ruta) throws IOException {
    	
    	InputStream reader = getServletContext().getResourceAsStream(ruta);
    	BufferedReader br = new BufferedReader(new InputStreamReader(reader));
    	
    	String pagina="",linea;
    	while((linea=br.readLine()) != null) {
    		pagina += linea;
    	}
    	
    	return pagina;
    }
    
    public Map<String, String> obtenerAsignaturas(){
    	
    	Map<String,String> mapa = new HashMap<>();
    	
    	mapa.put("ALED","Algoritmos y Estructuras de Datos");
    	mapa.put("RCOM", "Redes de Comunicaciones");
    	
    	return mapa;
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String pagina = this.getPlantilla("/notas.html");
		
		Map<String,String> mapa = this.obtenerAsignaturas();
		
		for (String acronimo : mapa.keySet()) {
			String nombre = mapa.get(acronimo);
			pagina = pagina.replace("<option></option>", "<option value='" + acronimo + "'>" 
			+ nombre + "</option>\n<option></option>");
		}
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	//Paso de perder tiempo a que ejecute correctamente, así que solo completaré lo que pide el ejercicio
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String acronimo = request.getParameter("asignatura");
		String email = request.getParameter("email");
		
		HttpSession sesion = request.getSession();
		Map<String,Float> notas = (Map<String, Float>) sesion.getAttribute(email);
		
		Float nota = notas.get(acronimo);
		
		String pagina = this.getPlantilla("/notas.html");
		String style="";
		
		if(nota >= 5) {
			style = "style='color:green;'";
		} else {
			style = "style='color:red;'";
		}
		
		pagina = pagina.replace("<h2></h2>", "<h2 " + style + ">Calificacion: " + nota + "</h2>");
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
	}

}
