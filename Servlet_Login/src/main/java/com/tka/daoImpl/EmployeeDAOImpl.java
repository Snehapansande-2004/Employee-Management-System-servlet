package com.tka.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.tka.dao.EmployeeDAO;
import com.tka.database.DatabaseConnection;
import com.tka.pojo.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {

	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	private static DatabaseConnection databaseConnection=null;
	
	public EmployeeDAOImpl() {
		super();
		databaseConnection=new DatabaseConnection();
	}
	@Override
	public void addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		
		
		try {
			connection=databaseConnection.openConnection();
			String sqlQuery="INSERT INTO employee (employeeFirstName, employeeLastName, employeeEmail, employeePhoneNo, employeeDepartement, employeeRole) VALUES ( ?, ?, ?, ?, ?, ?)";
			preparedStatement=connection.prepareStatement(sqlQuery);
			preparedStatement.setString(1, employee.getEmployeeFirstName());
			preparedStatement.setString(2, employee.getEmployeeLastName());
			preparedStatement.setString(3, employee.getEmployeeEmail());
			preparedStatement.setString(4, employee.getEmployeePhoneNo());
			preparedStatement.setString(5, employee.getEmployeeDepartement());
			preparedStatement.setString(6, employee.getEmployeeRole());
			preparedStatement.executeUpdate();
		} catch (Exception e) {
			System.out.println(e);
		}finally {
			closeConnection();
		}
		
	}
	public static void closeConnection() {
		try {
			if(preparedStatement!=null) {
				preparedStatement.close();
				preparedStatement=null;
			}
			if(resultSet!=null) {
				resultSet.close();
				resultSet=null;
			}
			if(statement!=null) {
				statement.close();
				statement=null;
			}
			if(connection!=null) {
				connection.close();
				connection=null;
			}
			System.out.println("Connection Close");
		}catch(SQLException e) {
			System.out.println(e);
		}
	}

}
