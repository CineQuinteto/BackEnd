package com.dest1.cinequinteto.repository;

import com.dest1.cinequinteto.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
}

