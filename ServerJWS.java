package ma.banque.ws;

import jakarta.xml.ws.Endpoint;

public class ServerJWS {
    public static void main(String[] args) {
        String url = "http://0.0.0.0:8082/BanqueWS";
        Endpoint.publish(url, new BanqueService());
        System.out.println("Service publié sur " + url);
        System.out.println("WSDL : http://localhost:8082/BanqueWS?wsdl");
    }
}
