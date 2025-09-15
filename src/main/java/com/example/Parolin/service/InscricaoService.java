package com.example.Parolin.service;

import com.example.Parolin.entity.Inscricao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Parolin.repository.InscricaoRepository;

@Service
public class InscricaoService {
	@Autowired
	private InscricaoRepository repo;
	
	public Inscricao save(Inscricao inscricao) {
		return repo.save(inscricao);
	}

}
