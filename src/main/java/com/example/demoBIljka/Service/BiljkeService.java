package com.example.demoBIljka.Service;

import com.example.demoBIljka.DTO.BiljkeDTO;
import com.example.demoBIljka.Model.Biljke;
import com.example.demoBIljka.Repository.BiljkeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BiljkeService {
    @Autowired
    private BiljkeRepository biljkeRepository;

    public Biljke newBiljka(BiljkeDTO biljkeDTO) {
        Biljke biljka = new Biljke();
        biljka.setNaziv(biljkeDTO.getNaziv());
        biljka.setCijena(biljkeDTO.getCijena());
        biljka.setTipBiljke(Biljke.tipBiljke.valueOf(biljkeDTO.getTipBiljke()));
        return biljkeRepository.save(biljka);
    }

    public List<Biljke> findAllBiljka() {
        return biljkeRepository.findAll();
    }

    public Biljke updateBiljka(Long id, BiljkeDTO biljkeDTO) {
        Biljke biljka = biljkeRepository.findById(id).orElse(null);
        if (biljka != null) {
            biljka.setNaziv(biljkeDTO.getNaziv());
            biljka.setCijena(biljkeDTO.getCijena());
            biljka.setTipBiljke(Biljke.tipBiljke.valueOf(biljkeDTO.getTipBiljke()));
            return biljkeRepository.save(biljka);
        } else {
            return null;
        }
    }

    public void deleteBiljka(Long id) {
        biljkeRepository.deleteById(id);
    }
}
