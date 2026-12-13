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
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter pw = response.getWriter();
		pw.print(pagina);
		pw.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession sesion = request.getSession();
		int numCalculos = (int) sesion.getAttribute("calculos");
		int suma = (int) sesion.getAttribute("suma");
		
		
		double altura = Double.parseDouble(request.getParameter("altura"))/100;
		
		double peso = Double.parseDouble(request.getParameter("peso"));
		
		double resultado = peso/(altura*altura);
		
		numCalculos++;
		suma += resultado;
		
		sesion.setAttribute("calculos", numCalculos);
		sesion.setAttribute("suma",suma);
		
		int avg = suma/numCalculos;
		
		InputStream file = getServletContext().getResourceAsStream("/imc.html");
		InputStreamReader r = new InputStreamReader(file);
		BufferedReader br = new BufferedReader(r);
		
		String pagina="",linea;
		
		while((linea=br.readLine()) != null) {
			pagina += linea;
		}	
		
		String condicion = "";
		
		
		if(resultado < 18.5) {
			condicion = "bajo";
			
		} else if(resultado > 18.5 && resultado < 24.9) {
			condicion = "normal";
		} else if(resultado > 25 && resultado < 29.9) {
			condicion = "sobrepeso";
		} else if(resultado > 30) {
			condicion = "obesidad";
		}
		
		String mensaje = "IMC:" + resultado + " (" + condicion + "). Cálculo nº" + numCalculos + ". Media: " + avg + ".";;
		
		pagina = pagina.replace("<h2></h2>", "<h2>" + mensaje + "</h2>");
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.close();
		
		
	}

}
