import java.io.*;
import java.net.*;

public class TCP_Client {
  String nomeServer = "localhost"; // Indirizzo del server locale
  int portaServer = 6789;          // Porta TCP su cui ascolta il server
  Socket miosocket;                // Socket per la connessione TCP
  BufferedReader tastiera;         // Stream per l'input da tastiera
  String stringaUtente;            // Stringa digitata dall'utente
  String stringaRicevutaDalServer; // Risposta ricevuta dal server
  DataOutputStream outVersoServer; // Stream di output verso il server
  BufferedReader inDalServer;      // Stream di input dal server

  
  public void comunica() {
    try {
      // Legge una riga da tastiera
      System.out.println("4 ...  inserisci la stringa da trasmettere al server:" + '\n');
      stringaUtente = tastiera.readLine();

      // Spedisce la stringa aggiungendo '\n' (necessario per sbloccare readLine() sul server)
      System.out.println("5 ... invio la stringa al server e attendo ...");
      outVersoServer.writeBytes(stringaUtente + '\n');

      // Attende e legge la riga di risposta inviata dal server
      stringaRicevutaDalServer = inDalServer.readLine();
      System.out.println("8 ... risposta dal server " + '\n' + stringaRicevutaDalServer);

      // Chiude la connessione TCP
      System.out.println("9 CLIENT: termina elaborazione e chiude connessione");
      miosocket.close();
    } catch (Exception e) {
      System.out.println(e.getMessage());
      System.out.println("Errore durante la comunicazione col server!");
      System.exit(1);
    }
  }

  public Socket connetti() {
    System.out.println("2 CLIENT partito in esecuzione ...");
    try {
      // Inizializza la lettura da tastiera
      tastiera = new BufferedReader(new InputStreamReader(System.in));

      // Avvia la connessione TCP (handshake) verso il server sulla porta 6789
      miosocket = new Socket(nomeServer, portaServer);

      // Associa gli stream di output e input al socket connesso
      outVersoServer = new DataOutputStream(miosocket.getOutputStream());
      inDalServer = new BufferedReader(new InputStreamReader(miosocket.getInputStream()));
    } catch (UnknownHostException e) {
      // Gestisce il caso in cui l'host non venga risolto (non chiude il programma)
      System.err.println("Host sconosciuto");
    } catch (Exception e) {
      // Gestisce altre eccezioni (es. server spento / ConnectException) terminando il processo
      System.out.println(e.getMessage());
      System.out.println("Errore durante la connessione!");
      System.exit(1);
    }
    return miosocket;
  }

  public static void main(String args[]) {
    TCP_Client cliente = new TCP_Client();
    cliente.connetti(); // Apre il socket e gli stream
    cliente.comunica(); // Invia il messaggio, legge la risposta e chiude
  }
}