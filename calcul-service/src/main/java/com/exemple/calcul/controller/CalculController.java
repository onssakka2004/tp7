package com.exemple.calcul.controller;

import com.exemple.calcul.model.Resultat;
import com.exemple.calcul.service.Calculatrice;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calcul")
@RefreshScope
public class CalculController {

    private final Calculatrice calculatrice;

    // Port de cette instance, lu dans la configuration (TP4, etape C.3)
    @Value("${server.port}")
    private int port;

    // Valeur absolue maximale des operandes, lue dans le depot de configuration
    @Value("${calcul.max-operande}")
    private int maxOperande;

    public CalculController(Calculatrice calculatrice) {
        this.calculatrice = calculatrice;
    }

    // Retourne une reponse 400 si a ou b depasse la limite, null sinon
    private ResponseEntity<String> verifierLimite(int a, int b) {
        if (Math.abs(a) > maxOperande || Math.abs(b) > maxOperande) {
            return ResponseEntity.badRequest()
                    .body("Erreur : operande hors limite (max " + maxOperande + ")");
        }
        return null;
    }

    @GetMapping(value = "/somme", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> somme(@RequestParam("a") int a,
                                        @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b);
        if (erreur != null) return erreur;
        System.out.println("[calcul-service:" + port + "] somme " + a + "+" + b);
        double result = calculatrice.somme(a, b);
        if (result == (long) result) {
            return ResponseEntity.ok(String.valueOf((long) result));
        }
        return ResponseEntity.ok(String.valueOf(result));
    }

    @GetMapping(value = "/soustraction", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> soustraction(@RequestParam("a") int a,
                                               @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b);
        if (erreur != null) return erreur;
        System.out.println("[calcul-service:" + port + "] soustraction " + a + "-" + b);
        double result = calculatrice.soustraction(a, b);
        if (result == (long) result) {
            return ResponseEntity.ok(String.valueOf((long) result));
        }
        return ResponseEntity.ok(String.valueOf(result));
    }

    @GetMapping(value = "/produit", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> produit(@RequestParam("a") int a,
                                          @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b);
        if (erreur != null) return erreur;
        System.out.println("[calcul-service:" + port + "] produit " + a + "*" + b);
        double result = calculatrice.produit(a, b);
        if (result == (long) result) {
            return ResponseEntity.ok(String.valueOf((long) result));
        }
        return ResponseEntity.ok(String.valueOf(result));
    }

    @GetMapping(value = "/produit/{a}/{b}", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> produitPath(@PathVariable("a") int a,
                                              @PathVariable("b") int b) {
        return produit(a, b);
    }

    @GetMapping(value = "/division", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> division(@RequestParam("a") int a,
                                           @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b);
        if (erreur != null) return erreur;
        System.out.println("[calcul-service:" + port + "] division " + a + "/" + b);
        if (b == 0) {
            return ResponseEntity.badRequest().body("Erreur : division par 0 impossible");
        }
        double result = calculatrice.division(a, b);
        if (result == (long) result) {
            return ResponseEntity.ok(String.valueOf((long) result));
        }
        return ResponseEntity.ok(String.valueOf(result));
    }

    // Methode generique GET /calcul/{operateur} appelee par OpenFeign
    @GetMapping(value = "/{operateur}", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> calculer(@PathVariable("operateur") String operateur,
                                           @RequestParam("a") int a,
                                           @RequestParam("b") int b) {
        ResponseEntity<String> erreur = verifierLimite(a, b);
        if (erreur != null) return erreur;
        switch (operateur.toLowerCase()) {
            case "somme":
                return somme(a, b);
            case "soustraction":
                return soustraction(a, b);
            case "produit":
                return produit(a, b);
            case "division":
                return division(a, b);
            default:
                return ResponseEntity.badRequest().body("Operateur inconnu : " + operateur);
        }
    }

    @GetMapping("/somme/detail")
    public Resultat sommeDetail(
            @RequestParam("a") int a,
            @RequestParam("b") int b) {
        System.out.println("[calcul-service:" + port + "] somme/detail " + a + "+" + b);
        return new Resultat(
                "somme",
                a,
                b,
                calculatrice.somme(a, b)
        );
    }
}
