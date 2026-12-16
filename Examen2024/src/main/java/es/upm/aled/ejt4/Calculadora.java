package es.upm.aled.ejt4;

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
 * Servlet implementation class Calculadora
 */
@WebServlet("/calculadora")
public class Calculadora extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Calculadora() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		InputStream fichero = getServletContext().getResourceAsStream("/calculadora.html");
		BufferedReader br = new BufferedReader(new InputStreamReader(fichero));
		
		String pagina = "",linea;
		while((linea = br.readLine()) != null){
			pagina += linea;
		}
		
		br.close();
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		InputStream fichero = getServletContext().getResourceAsStream("/calculadora.html");
		BufferedReader br = new BufferedReader(new InputStreamReader(fichero));
		
		String pagina = "",linea;
		while((linea = br.readLine()) != null){
			pagina += linea;
		}
		
			
		int num1 = Integer.parseInt(request.getParameter("num1"));
		int num2 = Integer.parseInt(request.getParameter("num2"));
		String operation = request.getParameter("operation");
		String style = "";
		
		int resultado = 0;
		
		if(operation.equals("sumar")) {
			resultado = num1 + num2;
		} else if(operation.equals("restar")) {
			resultado = num1 - num2;
		}
		
		if(resultado >= 0) {
			style = "'color:green;'";
		} else {
			style = "'color:red;'";
		}
		
		
		
		pagina = pagina.replace("<h2></h2>", "<h2 style=" + style + ">Resultado: " + resultado + "</h2>");
		
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.print(pagina);
		out.flush();
	}

}
