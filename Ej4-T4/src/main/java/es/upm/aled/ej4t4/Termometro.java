package es.upm.aled.ej4t4;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Servlet implementation class Termometro
 */
@WebServlet("/termometro")
public class Termometro extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Termometro() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
    public void init() throws ServletException {
    	getServletContext().setAttribute("CONSULTAS",0);
    }
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		InputStream file = getServletContext().getResourceAsStream("/termometro.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
				pagina += linea;
		
		Cookie[] cookies = request.getCookies();
	
		if(cookies != null) {
			
			for(Cookie c : cookies) {
				if(c.getName().equals("nombrepaciente")) {
					String nombre = c.getValue();
					pagina = pagina.replace("<h1 id='i1'>SALUDO</h1>", "<h1>Bienvenido, " + nombre + "</h1>");
				}
			}
		}
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String nombre = request.getParameter("nombre");
		float temperatura = Float.parseFloat(request.getParameter("temperatura"));
		
		String valoracion = "";
		
		if (temperatura < 37.5) valoracion = "normal";
	    else if (temperatura < 38) valoracion = "febrícula";
	    else valoracion = "fiebre";
		
		Cookie nombreuser = new Cookie("nombrepaciente",nombre);
		nombreuser.setMaxAge(30*24*60*60);
		response.addCookie(nombreuser);
		
		InputStream file = getServletContext().getResourceAsStream("/termometro.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
				pagina += linea;
		
		int consultas = (int) getServletContext().getAttribute("CONSULTAS");
		consultas++;
		
		pagina = pagina.replace("<h2></h2>", "<h2> Valoración de tu temperatura (" + temperatura + "): " + valoracion 
				+ ".Número de consultas a la web: " + consultas + "</h2>");
		
		Cookie[] cookies = request.getCookies();
		
		if(cookies != null) {
			
			for(Cookie c : cookies) {
				if(c.getName().equals("nombrepaciente")) {
					String name = c.getValue();
					pagina = pagina.replace("<h1 id='i1'>SALUDO</h1>", "<h1>Bienvenido, " + name + "</h1>");
				}
			}
		}
		
		
		getServletContext().setAttribute("CONSULTAS",consultas);
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
	}

}
