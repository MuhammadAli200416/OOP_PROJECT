package Class_Project;

import java.sql.*;

public class Database_Connection {
    public static Connection getCon(){
        try{
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            Connection con=DriverManager.getConnection("jdbc:ucanaccess://C:/OOP_PROJECT/DataBase.accdb");
            return con;
        }
        catch(Exception e){
            return null;
        }
    }
}
