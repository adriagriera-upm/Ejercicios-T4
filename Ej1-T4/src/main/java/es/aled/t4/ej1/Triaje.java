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
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
