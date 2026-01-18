package Model;

import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBC_Util_Class {

      static
      {
          try
          {
              Class.forName("com.mysql.cj.jdbc.Driver");
          }
          catch (ClassNotFoundException e)
          {
              e.printStackTrace();
          }
          System.out.println("Driver Is Register");
      }


      //Create Connection
      public static Connection getDBConnection() throws SQLException
      {
          final String  URL = "jdbc:mysql://localhost:3306/GARAGE_FORM_DB";
          final String USERNAME = "root";
          final String PASSWORD = "Rajesh@289";
          //Connection With Db
          Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
          return connection;
      }




      // Close  Connection
      public static void closeConnection(Connection connection, Statement statement) throws SQLException
      {
          if(connection != null)
          {
              connection.close();
          }

          if(statement != null )
          {
              statement.close();
          }
      }


}
