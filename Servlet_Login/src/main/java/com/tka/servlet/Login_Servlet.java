package com.tka.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.tka.daoImpl.LoginDAOImpl;
import com.tka.dao.LoginDAO;

/**
 * Servlet implementation class Login_Servlet
 */
@WebServlet("/Login_Servlet")
public class Login_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login_Servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Servlet at: doPost()");
		String username=request.getParameter("username");
		String password=request.getParameter("password");
		System.out.println("Username : "+username);
		System.out.println("Password : "+password);
		
		LoginDAO logindao=new LoginDAOImpl();
		boolean isValidUser=logindao.checkLogin(username,password);
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
//		RequestDispatcher dispatcher=request.getRequestDispatcher("dashboard.html");
//		dispatcher.forward(request, response);
		if(isValidUser)
		{
//			out.println("<html><body>");
//			out.println("<h1>Login Successful</h1>");
//			out.println("</html></body>");
//			response.getWriter().append("Login Successful.");
			RequestDispatcher dispatcher=request.getRequestDispatcher("dashboard.html");
			dispatcher.forward(request, response);
			
		}
		else
		{
//			out.println("<html><body>");
//			out.println("<h1>Login Failed</h1>");
//			out.println("</body></html>");
//			response.getWriter().append("Login Failed!!");
			out.println("<html><body>");
			RequestDispatcher dispatcher=request.getRequestDispatcher("Login_Failed_Servlet");
			dispatcher.include(request, response);
			out.println("</body></html>");
		}
	}

}
