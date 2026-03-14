package com.tka.daoImpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.tka.dao.DepartmentDAO;
import com.tka.database.DatabaseConnection;
import com.tka.pojo.Department;
public class DepartmentDAOImpl implements DepartmentDAO {

	
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	private static DatabaseConnection databaseConnection=null;
	
	public DepartmentDAOImpl() {
		super();
		databaseConnection=new DatabaseConnection();
	}
	@Override
	public void addDepartment(Department department) {
		// TODO Auto-generated method stub
		try {
			connection=databaseConnection.openConnection();
			String sqlQuery="INSERT INTO department (departmentName, desgination) VALUES ( ?, ?)";
			preparedStatement=connection.prepareStatement(sqlQuery);
			preparedStatement.setString(1, department.getDepartmentName());
			preparedStatement.setString(2, department.getDesgination());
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
