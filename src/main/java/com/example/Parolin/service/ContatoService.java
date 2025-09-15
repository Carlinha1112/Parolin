package com.example.Parolin.service;

import com.example.Parolin.entity.Contato;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Parolin.repository.ContatoRepository;

@Service
public class ContatoService {
	@Autowired
	private ContatoRepository repo;
	
	public Contato save(Contato contato) {
		return repo.save(contato);
	}

}
