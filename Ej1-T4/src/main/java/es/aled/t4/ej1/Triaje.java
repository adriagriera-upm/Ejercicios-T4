package es.aled.t4.ej1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;



/**
 * Servlet implementation class Triaje
 */
@WebServlet("/triaje")
public class Triaje extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Triaje() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public void init() throws ServletException {
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    	
    }
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		
		InputStream file = getServletContext().getResourceAsStream("/triaje.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		PacienteRepository repo = (PacienteRepository) getServletContext().getAttribute("repo");
		
		
		
		int numEspera = repo.getPacientes().size();
		
		String pagina="",linea;
		
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		
		pagina = pagina.replace("<h2></h2>", "<h2>Pacientes en espera: " + numEspera);
		
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		pw.print(pagina);
		pw.close();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String nombre = request.getParameter("nombre");
		String apellidos = request.getParameter("apellidos");
		String dni = request.getParameter("dni");
		int prioridad = Integer.parseInt(request.getParameter("prioridad"));
		Paciente nuevo = new Paciente(nombre,apellidos,dni);
		nuevo.setPrioridad(prioridad);
		
		
		
		PacienteRepository repo = (PacienteRepository) getServletContext().getAttribute("repo");
		
		
		boolean enRepo = false;
		
		for(Paciente p : repo.getPacientes()) {
			if(p.getDni() == nuevo.getDni()) {
				enRepo = true;
			}
		}
		
		
		String mensaje = "";
		if(!enRepo) {
			repo.addPaciente(nuevo);
			mensaje = "El paciente con prioridad" + prioridad + " ha sido añadido con éxito.";
			
		} else {
			mensaje = "El paciente ya se encuentra dentro del repositorio.";
		}
		
		InputStream file = getServletContext().getResourceAsStream("/triaje.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);
		
		String pagina="",linea;
		
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		
		pagina = pagina.replace("<h3></h3>", "<h3>" + mensaje + "</h3>");
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.close();
	}

}
