package com.alexzavalla.forohub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alexzavalla.forohub.model.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}