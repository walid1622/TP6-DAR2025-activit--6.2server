package rmiServer;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.rmi.registry.LocateRegistry;
import rmiService.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) throws Exception {

        LocateRegistry.createRegistry(1099); 

        BanqueImpl obj = new BanqueImpl();

        Context ctx = new InitialContext();
        ctx.rebind("banque", obj);

        System.out.println("Serveur RMI + JNDI démarré...");
    }
}
