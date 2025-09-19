package com.example.demoBIljka.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Biljke {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int biljkaId;
    private String naziv;
    private double cijena;
    @Enumerated(EnumType.STRING)
    private tipBiljke tipBiljke;

    public enum tipBiljke {
        VOCE, POVRCE, UKRAS
    }

    public int getBiljkaId() {
        return biljkaId;
    }

    public void setBiljkaId(int biljkaId) {
        this.biljkaId = biljkaId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public tipBiljke getTipBiljke() {
        return tipBiljke;
    }

    public void setTipBiljke(tipBiljke tipBiljke) {
        this.tipBiljke = tipBiljke;
    }
}
