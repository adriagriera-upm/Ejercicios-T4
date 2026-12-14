package es.upm.aled.ej3t4;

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

import es.upm.dit.aled.lab7.Paciente;
import es.upm.dit.aled.lab7.PacienteRepository;

/**
 * Servlet implementation class Baja
 */
@WebServlet("/baja")
public class Baja extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Baja() {
       
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		InputStream file = getServletContext().getResourceAsStream("/baja.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
				pagina += linea;
			
		PacienteRepository repo = (PacienteRepository) getServletContext().getAttribute("repo");
			
		for(Paciente p : repo.getPacientes()) {
			pagina = pagina.replace("<option></option", "<option value='" + p.getDni() + "'>" + p.getNombre() + " " + p.getApellido() + "</option>\n <option></option>");
			}
			
			
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");			
		out.println(pagina);
		out.close();
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
