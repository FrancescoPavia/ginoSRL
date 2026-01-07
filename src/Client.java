import java.io.*;
import java.net.Socket;
import java.util.Scanner;
import java.util.UUID;

public class Client implements Runnable{

    private ObjectInputStream objectInputStream ;
    private ObjectOutputStream objectOutputStream;
    private Scanner sc;
    private Verifica verifica;
    private Risposta_Verifica risposta_verifica;
    private Risposta_Token risposta_token;

    public Client(){

        new Thread(this).start();

    }

    @Override
    public void run(){

        try(Socket socket = new Socket("127.0.0.1", 9999)){

            objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectInputStream = new ObjectInputStream(socket.getInputStream());
            sc = new Scanner(System.in);
            int scelta;

            System.out.println("Collegamento con il server...\n");

            do {

                System.out.println("********MENU********\n");
                System.out.println("1) Registrazione");
                System.out.println("2) Login");
                System.out.println("3) Recupero password");
                System.out.println("4) Terminare");
                System.out.print("Inserisci la tua scelta: ");

                do {

                    scelta = sc.nextInt();
                    sc.nextLine();

                }while(scelta!=1 && scelta!=2 && scelta!=3 && scelta!=4);

                switch (scelta) {

                    case 1:
                        System.out.println("\n********REGISTRAZIONE********\n");

                        System.out.print("Codice fiscale: ");
                        String codice_fiscale = sc.nextLine();
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Cognome: ");
                        String cognome = sc.nextLine();
                        System.out.print("Telefono: ");
                        String telefono = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Via: ");
                        String via = sc.nextLine();
                        System.out.print("Civico: ");
                        String civico = sc.nextLine();
                        System.out.print("CAP: ");
                        String CAP = sc.nextLine();
                        System.out.print("Comune: ");
                        String comune = sc.nextLine();
                        System.out.print("Password: ");
                        String password = sc.nextLine();

                        Cliente cliente = new Cliente(codice_fiscale, nome, cognome, telefono, email, via, civico, CAP, comune, password);
                        objectOutputStream.writeObject(cliente);
                        System.out.println("\nCliente registrato!\n");

                        break;

                    case 2:
                        System.out.println("\n********LOGIN********\n");

                        System.out.print("Email: ");
                        String email1 = sc.nextLine();
                        System.out.print("Password: ");
                        String passowrd1 = sc.nextLine();

                        verifica = new Verifica(email1, passowrd1);
                        objectOutputStream.writeObject(verifica);

                        risposta_verifica  =  (Risposta_Verifica) objectInputStream.readObject();
                        System.out.println(risposta_verifica.getSatusCode() + ";" +  risposta_verifica.getText() + "\n");

                        if(risposta_verifica.getSatusCode()!=400){

                            System.out.println("********ORDINAZIONE PRODOTTO********\n");
                            System.out.println("Inserisci il nome del prodotto:");
                            String nome_prodotto = sc.nextLine();

                            Richiesta_Ordine richiestaOrdine = new Richiesta_Ordine(nome_prodotto);
                            objectOutputStream.writeObject(richiestaOrdine);

                            risposta_verifica  =  (Risposta_Verifica) objectInputStream.readObject();
                            System.out.println(risposta_verifica.getSatusCode() + ";" +  risposta_verifica.getText() + "\n");

                            if(risposta_verifica.getSatusCode()!=400)
                                System.out.println("\nOrdine effettuato!\n");

                            else
                                System.out.println("Prodotto non presente nel magazzino!\n");

                        }

                        else
                            System.out.println("\nLogin errato\n");

                        break;

                    case 3:
                        System.out.println("\n********RECUPERO PASSWORD********\n");

                        System.out.print("Inserisci la tua email per recuperare la password: ");
                        String emailRecupero = sc.nextLine();

                        Richiesta_Recupero_Password richiesta = new Richiesta_Recupero_Password(emailRecupero);
                        objectOutputStream.writeObject(richiesta);

                        risposta_token = (Risposta_Token) objectInputStream.readObject();

                        Risposta_Token rt = (Risposta_Token) risposta_token;
                        System.out.println("Token ricevuto: " + rt.getToken());

                        System.out.print("Inserisci la nuova password: ");
                        String nuovaPassword = sc.nextLine();

                        objectOutputStream.writeObject(new Cambio_Password(rt.getCf(), rt.getToken(), nuovaPassword));
                        objectOutputStream.flush();

                        break;

                    case 4:
                        System.out.println("Termine programma");

                        break;

                }

            }while(scelta!=4);

            socket.close();

        }
        catch(Exception e){

            e.printStackTrace();

        }

    }

}
