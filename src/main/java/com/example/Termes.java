/*
* File: Termes.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft I/N
* Date: 2026-05-24
* Github: https://github.com/Bletox/Dolgozat_termesfigyelo.git
* Licenc: MIT
*/

package com.example;

public class Termes {

    private int sorszam;
    private String nev;
    private String dulo;
    private int termesmennyiseg;
    private String datum;

    public Termes(
            int sorszam,
            String nev,
            String dulo,
            int termesmennyiseg,
            String datum) {

        this.sorszam = sorszam;
        this.nev = nev;
        this.dulo = dulo;
        this.termesmennyiseg = termesmennyiseg;
        this.datum = datum;
    }

    public int getSorszam() {
        return sorszam;
    }

    public void setSorszam(int sorszam) {
        this.sorszam = sorszam;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getDulo() {
        return dulo;
    }

    public void setDulo(String dulo) {
        this.dulo = dulo;
    }

    public int getTermesmennyiseg() {
        return termesmennyiseg;
    }

    public void setTermesmennyiseg(int termesmennyiseg) {
        this.termesmennyiseg = termesmennyiseg;
    }

    public String getDatum() {
        return datum;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    @Override
    public String toString() {
        return nev + " " + dulo;
    }
}