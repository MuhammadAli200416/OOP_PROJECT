
package Class_Project;
import java.sql.*;
import java.util.ArrayList;

public class Faculty{
    Connection con=Database_Connection.getCon();
    ArrayList<Users> faculty=new ArrayList<>();
    public void setCredentials() throws Exception{
        Connection con = null;
        Statement st = null;
        try
        {
            con = Database_Connection.getCon();
            st = con.createStatement();
            ResultSet rs=st.executeQuery("select * from Faculty");
            if(rs.next()){
                do{
                   String user=rs.getString("Users");
                   String pass=rs.getString("Password");
                   String email=rs.getString("Email");
                   String access=rs.getString("Access");
                   faculty.add(new Users(user,pass,email,access));
                }while(rs.next());
            }
        }
        catch(Exception e)
           {
               throw new Exception("Field empty");
           }
    }
    public boolean checkCredentials(String user,String pass,String access){
        for(int i=0;i<faculty.size();i++){
            if((user.equals(faculty.get(i).getUserName()) 
                &&pass.equals(faculty.get(i).getPassword())) && faculty.get(i).access.equals("Allow")){
                return true;
            }
        }
        return false;
    }
}
