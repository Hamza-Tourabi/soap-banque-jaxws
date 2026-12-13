package ma.banque.app;

import ma.banque.client.BanqueService;
import ma.banque.client.BanqueWS;
import ma.banque.client.Compte;

public class Client {
    public static void main(String[] args) {
        // Proxy SOAP généré par wsimport
        BanqueService proxy = new BanqueWS().getBanqueServicePort();

        System.out.println("100 EUR = " + proxy.conversion(100) + " DH");

        Compte c = proxy.getCompte(1);
        System.out.println("Compte " + c.getCode() + " : solde = " + c.getSolde());

        System.out.println("Liste des comptes :");
        for (Compte cpt : proxy.getComptes()) {
            System.out.println("  " + cpt.getCode() + " -> " + cpt.getSolde());
        }
    }
}
