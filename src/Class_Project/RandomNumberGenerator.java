
package Class_Project;
import java.util.Random;

public class RandomNumberGenerator {
    static Random rand=new Random();
    public static int code=rand.nextInt(999999);
    public static int getCode(){
        return code;
    }
}
