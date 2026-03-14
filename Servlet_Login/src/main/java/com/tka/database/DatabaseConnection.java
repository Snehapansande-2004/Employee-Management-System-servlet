package com.tka.database;
import java.sql.*;
public class DatabaseConnection {

	private static String driver_class="com.mysql.cj.jdbc.Driver";
	private static String database_url="jdbc:mysql://localhost:3306/";
	private static String database_name="batch423";
	private static String username="root";
	private static String password="snehapansande@2201";
	private static Connection connection=null;
	
	public DatabaseConnection()
	{
		super();
	}
	public static Connection openConnection()
	{
		try {
			Class.forName(driver_class);
			connection=java.sql.DriverManager.getConnection(database_url+database_name, username, password);	
		}
		catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e)
		{
			System.out.println(e);
		}
		return connection;
	}
}