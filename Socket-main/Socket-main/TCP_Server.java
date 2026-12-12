import java.io.*;
import java.net.*;
import java.util.*;

public class TCP_Server {
  ServerSocket server = null;      // Socket di ascolto per le richieste di connessione
  Socket client = null;            // Socket dedicato al singolo client connesso
  String stringaRicevuta = null;   // Stringa ricevuta dal client
  String stringaModificata = null; // Stringa elaborata (maiuscola)
  BufferedReader inDalClient;      // Stream di input dal client
  DataOutputStream outVersoClient; // Stream di output verso il client

  public Socket attendi() {
    try {
      System.out.println("1 SERVER partito in esecuzione ...");

      // Apre il server in ascolto sulla porta TCP 6789
      server = new ServerSocket(6789);

      // Resta in attesa di un client (bloccante) e crea il socket dedicato
      client = server.accept();

      // Chiude il ServerSocket per impedire connessioni da altri client (server mono-client)
      server.close();

      // Associa gli stream di lettura e scrittura al socket del client
      inDalClient = new BufferedReader(new InputStreamReader(client.getInputStream()));
      outVersoClient = new DataOutputStream(client.getOutputStream());
    } catch (Exception e) {
      System.out.println(e.getMessage());
      System.out.println("Errore durante l'istanza del server !");
      System.exit(1);
    }
    return client;
  }

  public void comunica() {
    try {
      // Resta in attesa di una riga di testo terminata da '\n'
      System.out.println("3 benvenuto client, scrivi una frase e la trasformo in maiuscolo. Attendo ...");
      stringaRicevuta = inDalClient.readLine();
      System.out.println("6 ricevuta la stringa dal cliente : " + stringaRicevuta);

      // Trasforma la stringa in maiuscolo e la rispedisce aggiungendo '\n'
      stringaModificata = stringaRicevuta.toUpperCase();
      System.out.println("7 invio la stringa modificata al client ...");
      outVersoClient.writeBytes(stringaModificata + '\n');

      // Chiude la connessione con il client e termina
      System.out.println("9 SERVER: fine elaborazione  ... buona notte!");
      client.close();
    } catch (Exception e) {
      System.out.println(e.getMessage());
      System.out.println("Errore durante la connessione...");
      System.exit(2);
    }
  }

  public static void main(String args[]) {
    TCP_Server servente = new TCP_Server();
    servente.attendi();  // Attende un client e stabilisce la connessione
    servente.comunica(); // Riceve, trasforma, risponde e chiude
  }
}