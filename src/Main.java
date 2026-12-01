import java.util.*;
import java.net.*;
import java.io.*;

public class Main {
    public static void main(String[] args)
            throws Exception{

        Scanner kb = new Scanner(System.in);

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Registration");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");

            String choice = kb.nextLine();

            if (choice.equals("3")){
                break;
            }

            if (!choice.equals("1") && !choice.equals("2")) {
                System.out.println("Invalid value!");
                continue;
            }

            Socket socket = new Socket("localhost",2026);
            System.out.println("Connected to the server!");

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            System.out.print("Login: ");
            String login = kb.nextLine();

            System.out.print("Password: ");
            String passwd = kb.nextLine();

            out.println(choice);
            out.println(login);
            out.println(passwd);

            System.out.println("Server response: " + in.nextLine());

        }

    }
}
 
