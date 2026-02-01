
package Class_Project;
import java.sql.*;

public class Users {
    protected String userName;
    protected String password;
    protected String email;
    protected String access;
    public Users(String userName,String password,String email,String access){
        this.userName=userName;
        this.password=password;
        this.email=email;
        this.access=access;
    }
    public String getUserName(){
        return userName;
    }
    public String getPassword(){
        return password;
    }
    public String getemail(){
        return email;
    }
    public String getAccess(){
        return access;
    }
    public void setUserName(String userName){
        this.userName=userName;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setAccess(String access){
        this.access=access;
    }
}
