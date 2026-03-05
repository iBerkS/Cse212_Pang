import java.io.*;   //FileWriter , BufferedReader , FileReader , IOException
import java.util.HashMap;
import java.util.Map;

public class UserManager {

    private static final String USER_FILE = "data/users.csv";

    public static void registerUser(String username , String password){
        try{
            FileWriter fw = new FileWriter(USER_FILE , true);
            fw.write(username + "," + password + "\n");
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static boolean validateLogin(String username , String password){
        try{

            BufferedReader br = new BufferedReader(new FileReader(USER_FILE));
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split(",");
                if(parts[0].equals(username) && parts[1].equals(password)){//kontrol
                    br.close();
                    return true;
                }
            }
            br.close();
        }catch(IOException e){
            e.printStackTrace();
        }
        return false;
    }


}
