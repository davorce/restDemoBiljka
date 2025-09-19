package com.example.demoBIljka.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BiljkeDTO {
    public String naziv;
    public double cijena;
    public String tipBiljke;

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

    public String getTipBiljke() {
        return tipBiljke;
    }

    public void setTipBiljke(String tipBiljke) {
        this.tipBiljke = tipBiljke;
    }
}
