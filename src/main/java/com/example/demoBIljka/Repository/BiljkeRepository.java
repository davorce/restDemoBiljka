package com.example.demoBIljka.Repository;

import com.example.demoBIljka.Model.Biljke;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BiljkeRepository extends JpaRepository<Biljke, Long> {
}
