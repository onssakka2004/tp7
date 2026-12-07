package com.exemple.calcul.controller;

import com.exemple.calcul.model.Resultat;
import com.exemple.calcul.service.Calculatrice;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calcul")
public class CalculController {

    private final Calculatrice calculatrice;

    // Port de cette instance, lu dans la configuration
    @Value("${server.port}")
    private int port;

    public CalculController(Calculatrice calculatrice) {
        this.calculatrice = calculatrice;
    }

    @GetMapping(value = "/somme", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> somme(@RequestParam("a") int a,
                                        @RequestParam("b") int b) {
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
