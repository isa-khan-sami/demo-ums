import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Login {
    public boolean authenticate(String username, String password) {

        try {
            RandomAccessFile raf = new RandomAccessFile("admin.txt", "r");
            String line = raf.readLine();
            String [] data = line.split(",");
            String user = data[0];
            String pass = data[1];
            raf.close();

            if(username.equals(user) && password.equals(pass)) {
                return true;
            }

            else {
                System.out.println("LOGIN FAILED!");
            }


        }

        catch (FileNotFoundException ex) {
            System.out.println("File not found!");

        }
        catch (IOException ex) {
            System.out.println("IO error!");
        }

        return false;

    }
}
