package ma.banque.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "BanqueWS")
public class BanqueService {

    // Taux fictif EUR -> MAD, à adapter
    private static final double TAUX_EUR_MAD = 10.8;

    @WebMethod
    public double conversion(@WebParam(name = "montant") double mt) {
        return mt * TAUX_EUR_MAD;
    }

    @WebMethod
    public Compte getCompte(@WebParam(name = "code") int code) {
        return new Compte(code, Math.random() * 9000);
    }

    @WebMethod
    public List<Compte> getComptes() {
        return List.of(
                new Compte(1, Math.random() * 9000),
                new Compte(2, Math.random() * 9000),
                new Compte(3, Math.random() * 9000));
    }
}
