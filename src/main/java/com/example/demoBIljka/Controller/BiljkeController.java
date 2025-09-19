package com.example.demoBIljka.Controller;

import com.example.demoBIljka.DTO.BiljkeDTO;
import com.example.demoBIljka.Model.Biljke;
import com.example.demoBIljka.Service.BiljkeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/biljke")
public class BiljkeController {
    @Autowired
    private BiljkeService biljkeService;

    @PostMapping("/new")
    ResponseEntity<?> newBiljka(@RequestBody BiljkeDTO biljkeDTO) {
        return ResponseEntity.ok(biljkeService.newBiljka(biljkeDTO));
    }

    @GetMapping("/all")
    ResponseEntity<?> findAllBiljka() {
        return ResponseEntity.ok(biljkeService.findAllBiljka());
    }

    @PutMapping("/update/{id}")
    ResponseEntity<?> updateBiljka(@PathVariable Long id,@RequestBody BiljkeDTO biljkeDTO) {
        Biljke biljka = biljkeService.updateBiljka(id, biljkeDTO);
        if (biljka != null) {
            return ResponseEntity.ok(biljka);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<?> deleteBiljka(@PathVariable Long id){
        biljkeService.deleteBiljka(id);
        return ResponseEntity.ok().build();
    }
}
