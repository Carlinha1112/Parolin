package com.example.Parolin.repository;

import com.example.Parolin.entity.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
	
}
