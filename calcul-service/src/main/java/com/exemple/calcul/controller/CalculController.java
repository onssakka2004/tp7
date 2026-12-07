
package com.exemple.calcul.controller;

import com.exemple.calcul.model.Resultat;
import com.exemple.calcul.service.Calculatrice;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calcul")
public class CalculController {

    private final Calculatrice calculatrice;

    public CalculController(Calculatrice calculatrice) {
        this.calculatrice = calculatrice;
    }

    @GetMapping("/somme")
    public double somme(@RequestParam double a,
                        @RequestParam double b) {
        return calculatrice.somme(a, b);
    }

    @GetMapping("/soustraction")
    public double soustraction(@RequestParam double a,
                               @RequestParam double b) {
        return calculatrice.soustraction(a, b);
    }

    @GetMapping("/produit")
    public double produit(@RequestParam double a,
                          @RequestParam double b) {
        return calculatrice.produit(a, b);
    }

    @GetMapping("/division")
    public double division(@RequestParam double a,
                           @RequestParam double b) {
        return calculatrice.division(a, b);
    }

    @GetMapping("/somme/detail")
    public Resultat sommeDetail(
            @RequestParam("a") int a,
            @RequestParam("b") int b) {

        return new Resultat(
                "somme",
                a,
                b,
                calculatrice.somme(a, b)
        );
    }
}
