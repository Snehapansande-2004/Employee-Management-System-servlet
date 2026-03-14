package com.tka.daoImpl;
import java.sql.*;

import com.tka.dao.LoginDAO;
import com.tka.database.DatabaseConnection;
public class LoginDAOImpl implements LoginDAO{
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	private static DatabaseConnection databaseConnection=null;
public LoginDAOImpl()
{
	super();
	databaseConnection=new DatabaseConnection();
}
	public boolean checkLogin(String username,String password)
	{
		boolean isValidUser=false;
		try {
			connection=databaseConnection.openConnection();
			String sqlQuery="SELECT * FROM LoginData WHERE username=? AND password =?";
			preparedStatement=connection.prepareStatement(sqlQuery);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{
				if(resultSet.getString("username").equals(username) &&
						resultSet.getString("password").equals(password))
						{
							isValidUser=true;
						}
				else {
					isValidUser=false;
				}
				
			}	
		} catch (SQLException e) {
			System.out.println(e);
		}finally 
		{
			closeConnection();
		}
	
		return isValidUser;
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
	

