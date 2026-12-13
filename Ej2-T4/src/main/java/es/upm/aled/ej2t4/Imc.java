package es.upm.aled.ej2t4;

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

/**
 * Servlet implementation class Imc
 */
@WebServlet("/imc")
public class Imc extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Imc() {
        // TODO Auto-generated constructor stub
    }
    


	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession sesion = request.getSession();
		sesion.setAttribute("calculos",Integer.valueOf(0));
		sesion.setAttribute("suma", Integer.valueOf(0));
		
		InputStream file = getServletContext().getResourceAsStream("/imc.html");
		InputStreamReader r = new InputStreamReader(file);
		BufferedReader br = new BufferedReader(r);
		
		String pagina="",linea;
		
		while((linea=br.readLine()) != null) {
			pagina += linea;
		}
		
		pagina = pagina.replace("<h2></h2>", "<h2>Aún no has hecho ningún cálculo</h2>");
		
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
