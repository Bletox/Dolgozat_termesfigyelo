/*
* File: Filekezelo.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft I/N
* Date: 2026-05-24
* Github: https://github.com/Bletox/Dolgozat_termesfigyelo.git
* Licenc: MIT
*/


package com.example;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Filekezelo {

    private List<Termes> termesLista;

    public Filekezelo() {

        termesLista = new ArrayList<>();

        try {

            InputStream is =
                    getClass().getResourceAsStream(
                            "termes.txt");

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(is));

            br.readLine();

            String sor;

            while ((sor = br.readLine()) != null) {

                String[] tomb = sor.split(":");

                int sorszam =
                        Integer.parseInt(tomb[0]);

                String nev =
                        tomb[1];

                String dulo =
                        tomb[2];

                int termesmennyiseg =
                        Integer.parseInt(tomb[3]);

                String datum =
                        tomb[4];

                Termes termes =
                        new Termes(
                                sorszam,
                                nev,
                                dulo,
                                termesmennyiseg,
                                datum
                        );

                termesLista.add(termes);
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public List<Termes> getTermesLista() {
        return termesLista;
    }

    public long buzaDuloSzam() {

        return termesLista.stream()
                .filter(t ->
                        t.getNev().equals("búza"))
                .count();
    }

    public int buzaOsszesen() {

        return termesLista.stream()
                .filter(t ->
                        t.getNev().equals("búza"))
                .mapToInt(
                        Termes::getTermesmennyiseg)
                .sum();
    }

}