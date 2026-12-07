
package com.exemple.calcul.model;

public class Resultat {

    private String operation;
    private int a;
    private int b;
    private double resultat;

    // Constructeur sans argument
    public Resultat() {
    }

    // Constructeur avec paramètres
    public Resultat(String operation, int a, int b, double resultat) {
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.resultat = resultat;
    }

    // Getters
    public String getOperation() {
        return operation;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public double getResultat() {
        return resultat;
    }

    // Setters
    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setA(int a) {
        this.a = a;
    }

    public void setB(int b) {
        this.b = b;
    }

    public void setResultat(double resultat) {
        this.resultat = resultat;
    }
}
