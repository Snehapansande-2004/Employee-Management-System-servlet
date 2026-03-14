package com.tka.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.tka.dao.DepartmentDAO;
import com.tka.dao.EmployeeDAO;
import com.tka.daoImpl.DepartmentDAOImpl;
import com.tka.daoImpl.EmployeeDAOImpl;
import com.tka.pojo.Department;
import com.tka.pojo.Employee;

/**
 * Servlet implementation class Add_Employee_Servlet
 */
@WebServlet("/Add_Employee_Servlet")
public class Add_Employee_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Add_Employee_Servlet() {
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
		System.out.println("Employee Servlet");
		
	        String employeeFirstName = request.getParameter("employeeFirstName");
	        String employeeLastName = request.getParameter("employeeLastName");
	        String employeeEmail = request.getParameter("employeeEmail");
	        String employeePhoneNo = request.getParameter("employeePhoneNo");
	        String employeeDepartement = request.getParameter("employeeDepartement");
	        String employeeRole = request.getParameter("employeeRole");
      
	        System.out.println("Employee Name: " + employeeFirstName + " " + employeeLastName);
	        System.out.println("Employee Email: " + employeeEmail);
	        System.out.println("Employee Phone No: " + employeePhoneNo);
	        System.out.println("Employee Department: " + employeeDepartement);
	        System.out.println("Employee Role: " + employeeRole);
	        
	 
	        EmployeeDAO employeeDAO = new EmployeeDAOImpl();
	        Employee employee = new Employee();
	        employee.setEmployeeFirstName(employeeFirstName);
	        employee.setEmployeeLastName(employeeLastName);
	        employee.setEmployeeEmail(employeeEmail);
	        employee.setEmployeePhoneNo(employeePhoneNo);
	        employee.setEmployeeDepartement(employeeDepartement);
	        employee.setEmployeeRole(employeeRole);
	        employeeDAO.addEmployee(employee);	
	}

}
