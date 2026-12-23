
package service;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurRMI {

    public static void main(String[] args) {
        try {
            BanqueServiceImpl service = new BanqueServiceImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("BanqueService", service);

            System.out.println("Serveur RMI démarré...");
            System.out.println("Service bancaire prêt.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
