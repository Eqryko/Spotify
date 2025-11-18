import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        API api = new API();
        Scanner scan = new Scanner(System.in);
        Database db = null;
        try {

            db = Database.getIstance();
        } catch (SQLException e) {
            System.err.println("Errore connessione DB: " + e.getMessage());
            System.exit(-1);
        }

        System.out.print(
                """
                        1 - Stato API
                        2 - Lista Artisti
                        3 - Dettagli Artista
                        4 - Canzoni Artista
                        5 - Crea Artista
                        6 - Aggiorna Artista
                        7 - Elimina Artista
                        8 - Lista Canzoni
                        9 - Dettagli Canzone
                        Scelta: """
        );
        int choice = scan.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Stato di salute dell'API: " + api.getHealth());
                break;
            case 2:
                System.out.println("Lista Artisti: " + "\n" + api.getArtisti());
                break;
            case 3:
                System.out.print("Inserisci ID: ");
                int id = scan.nextInt();
                System.out.println("Dettagli Artista: " + api.getArtista(id));
                break;
            case 4:
                System.out.println("Inserisci ID: ");
                id = scan.nextInt();
                System.out.println("Dettagli Canzoni dell'artista: " + api.getCanzoniArtista(id));
                break;
            case 5:
                System.out.print("Crea nuovo artista:" + "\n" + "Nome: ");
                scan.nextLine();
                String nome = scan.nextLine();
                System.out.print("Paese: ");
                String paese = scan.nextLine();
                System.out.print("Genere: ");
                String genere = scan.nextLine();
                if (api.createArtista(nome, paese, genere)) {
                    System.out.println("Artista aggiunto con successo");
                    Artista artistaDB = new Artista(nome, paese, genere);
                    db.insertArtista(artistaDB);
                } else {
                    System.out.println("Artista non aggiunto");
                }
                break;
            case 6:
                System.out.print("Aggiorna artista: " + "\n" + "ID: ");
                scan.nextLine();
                id = scan.nextInt();
                System.out.print("Nome: ");
                scan.nextLine();
                nome = scan.nextLine();
                System.out.print("Paese: ");
                paese = scan.nextLine();
                System.out.print("Genere: ");
                genere = scan.nextLine();
                Artista artista = new Artista(id, nome, paese, genere);
                if (api.updateArtista(artista))
                    System.out.println("Artista aggiornato con successo");
                else
                    System.out.println("Artista non aggiornato");
                break;
            case 7:
                System.out.print("Elimina artista: " + "\n" + "ID: ");
                scan.nextLine();
                id = scan.nextInt();
                if (api.deleteArtista(id))
                    System.out.println("Artista eliminato con successo");
                else
                    System.out.println("Artista non eliminato");
                break;
            case 8:
                System.out.println("Lista Canzoni: " + "\n" + api.getCanzoni());
                break;
            case 9:
                System.out.print("Inserisci ID: ");
                id = scan.nextInt();
                System.out.println("Dettagli Canzone: " + api.getCanzone(id));
                break;
            default:
                System.out.println("Selezione non valida");
                break;
        }
    }
}