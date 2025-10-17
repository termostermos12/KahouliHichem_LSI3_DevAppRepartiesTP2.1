package client;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Scanner;

public class client {
    public static void main(String[] args) 
    {
        Scanner intScanner = new Scanner(System.in);
        Scanner strScanner = new Scanner(System.in);

        String op="",forma="-?\\d+\\s[+\\-/]\\s-?\\d+";

        boolean ok = true ,ok1 = true,ok2 = true;


        try
        {
            InetAddress serverIP = InetAddress.getLocalHost();

            System.out.println("Je suis un client pas encore connecté…");

            Socket socket = new Socket(serverIP, 1234);
            System.out.println("je suis un client connecté");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


            while (ok) {
    while (ok1) {
        System.out.print("Entrer une opération (ex: 5 + 3) ou 'exit' pour quitter : ");
        op = strScanner.nextLine().trim();
        if (op.equalsIgnoreCase("exit")) {
            ok = false;
            break;
        }
        if (op.matches("-?\\d+\\s[+\\-/]\\s-?\\d+")) {
            ok1 = false;
        } else {
            System.out.println("Format invalide. Réessayez.");
        }
    }
    if (!ok) break;

    out.println(op);
    out.flush();
    int r = in.read();
    System.out.println("La resulta envoi par le serveur est :"+r+".");
    String response = in.readLine();
    System.out.println("La réponse envoyée par le serveur est : " + response);

    ok1 = true;
}

            socket.close();
            System.out.println("connexion ferme .");

        }catch(IOException e )
        {
            e.printStackTrace();
        }

    }

}