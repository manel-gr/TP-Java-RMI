package client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.EBanqueRemote;

public class ClientRMI {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            EBanqueRemote banque =
                    (EBanqueRemote) registry.lookup("BanqueService");

            System.out.println("Résultat de conversion : "
                    + banque.conversion(100));

            System.out.println("Date du serveur : "
                    + banque.GetServeurDate());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}