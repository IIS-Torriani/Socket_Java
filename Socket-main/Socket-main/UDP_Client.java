import java.io.*;
import java.net.*;
class UDPClient {
  public static void main(String args[]) throws Exception {
    // Porta di ascolto del server
    int portaServer = 6789;
    // Risolve il nome "localhost" nell'indirizzo IP locale (127.0.0.1)
    InetAddress IPServer = InetAddress.getByName("localhost");

    // Buffer di byte per i dati in uscita e in entrata (dimensione massima 1024 byte)
    byte[] bufferOUT = new byte[1024];
    byte[] bufferIN = new byte[1024];

    // Stream per leggere righe di testo digitate dall'utente da tastiera
    BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    // Crea il socket UDP del client (il sistema operativo assegna una porta effimera libera)
    DatagramSocket clientSocket = new DatagramSocket();
    System.out.println("Client pronto - inserisci un dato da inviare:");

    // Legge il messaggio da tastiera e lo converte in un array di byte
    String daSpedire = input.readLine();
    bufferOUT = daSpedire.getBytes();

    // Crea il pacchetto UDP con dati, lunghezza, IP e porta del server, poi lo invia
    DatagramPacket sendPacket = 
      new DatagramPacket(bufferOUT, bufferOUT.length, IPServer, portaServer);
    clientSocket.send(sendPacket);

    // Prepara il pacchetto per la risposta e resta in attesa (operazione bloccante)
    DatagramPacket receivePacket = new DatagramPacket(bufferIN, bufferIN.length);
    clientSocket.receive(receivePacket);

    // Converte i byte ricevuti in stringa
    String ricevuto = new String(receivePacket.getData());

    // Estrae la lunghezza reale del messaggio e tronca la stringa per eliminare i byte nulli residui
    int numCaratteri = receivePacket.getLength();
    ricevuto = ricevuto.substring(0, numCaratteri);

    System.out.println("dal SERVER:" + ricevuto);

    // Chiude il socket liberando le risorse di rete
    clientSocket.close();
  }
}