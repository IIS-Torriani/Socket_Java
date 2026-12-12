import java.net.*;

class UDPServer {
  public static void main(String args[]) throws Exception {
    // Crea il socket UDP del server in ascolto sulla porta fissa 6789
    DatagramSocket serverSocket = new DatagramSocket(6789);
    // Flag per controllare il ciclo di servizio del server
    boolean attivo = true;
    // Buffer di byte per la ricezione e l'invio dei dati
    byte[] bufferIN = new byte[1024];
    byte[] bufferOUT = new byte[1024];

    System.out.println("SERVER avviato...");

    while (attivo) {
      // Prepara il pacchetto per ricevere un datagramma dal client
      DatagramPacket receivePacket = 
        new DatagramPacket(bufferIN, bufferIN.length);

      // Attende l'arrivo di un pacchetto UDP (operazione bloccante)
      serverSocket.receive(receivePacket);

      // Converte i byte ricevuti in stringa e la tronca alla lunghezza effettiva del messaggio
      String ricevuto = new String(receivePacket.getData());
      int numCaratteri = receivePacket.getLength();
      ricevuto = ricevuto.substring(0, numCaratteri);
      System.out.println("RICEVUTO: " + ricevuto);

      // Estrae indirizzo IP e porta del client mittente dall'intestazione del pacchetto
      InetAddress IPClient = receivePacket.getAddress();
      int portaClient = receivePacket.getPort();

      // Elabora il messaggio (conversione in maiuscolo) e lo trasforma in byte
      String daSpedire = ricevuto.toUpperCase();
      bufferOUT = daSpedire.getBytes();

      // Crea il pacchetto di risposta indirizzato al client mittente e lo invia
      DatagramPacket sendPacket = 
        new DatagramPacket(bufferOUT, bufferOUT.length, IPClient, portaClient);
      serverSocket.send(sendPacket);

      // Se il client ha inviato "fine" (case-sensitive), imposta il flag per uscire dal ciclo
      if (ricevuto.equals("fine")) {
        System.out.println("SERVER IN CHIUSURA. Buona serata.");
        attivo = false;
      }
    }

    // Chiude il socket del server al termine del ciclo
    serverSocket.close();
  }
}