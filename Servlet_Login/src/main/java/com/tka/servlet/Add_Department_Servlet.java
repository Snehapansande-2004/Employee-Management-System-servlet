package com.tka.servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.tka.dao.DepartmentDAO;
import com.tka.daoImpl.DepartmentDAOImpl;
import com.tka.pojo.Department;

/**
 * Servlet implementation class Department_Servlet
 */
@WebServlet("/Add_Department_Servlet")
public class Add_Department_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Add_Department_Servlet() {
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
		System.out.println("Department Servlet");
		
	        String departmentName = request.getParameter("departmentName");
	        String desgination = request.getParameter("desgination");
	        System.out.println("Department Name: " + departmentName);
	        System.out.println("Desgination: " + desgination);
	 
	        
	        DepartmentDAO departmentDAO = new DepartmentDAOImpl();
	        Department department = new Department();
	        
	        department.setDepartmentName(departmentName);
	        department.setDesgination(desgination);
	        departmentDAO.addDepartment(department); 	       	               
	}

}
