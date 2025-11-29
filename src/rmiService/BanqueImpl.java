package rmiService;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;
import metier.Compte;

public class BanqueImpl extends UnicastRemoteObject implements IBanque {

    private Map<Integer, Compte> comptes = new HashMap<>();

    public BanqueImpl() throws RemoteException {}

    @Override
    public String creerCompte(Compte c) {
        if (comptes.containsKey(c.getCode()))
            return "Compte déjà existant.";
        comptes.put(c.getCode(), c);
        return "Compte créé : " + c;
    }

    @Override
    public String getInfoCompte(int code) {
        Compte c = comptes.get(code);
        return (c != null) ? c.toString() : "Compte introuvable.";
    }
}
