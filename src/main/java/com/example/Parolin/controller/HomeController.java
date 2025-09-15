package com.example.Parolin.controller;

import com.example.Parolin.entity.Contato;
import com.example.Parolin.entity.Inscricao;
import com.example.Parolin.repository.ContatoRepository; 
import com.example.Parolin.repository.InscricaoRepository;
import com.example.Parolin.service.InscricaoService;
import com.example.Parolin.service.ContatoService;
import jakarta.validation.Valid;
import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

	@Autowired
	private ContatoRepository contatoRepository;
	
	@Autowired
	private InscricaoRepository inscricaoRepository;
	
	@Autowired
	private InscricaoService inscricaoService;
	
	@Autowired
	private ContatoService contatoService;
	
	private void addCursosToModel(Model model) {
		model.addAttribute("cursos", Arrays.asList("Artesanato", "Artes Marciais", "Futebol", "Projeto Imagine"));
	}
	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/projetossociais")
	public String projetosSociais() {
		return "projetossociais";
	}
	
	@GetMapping("/contato")
	public String contatoForm(Model model) {
		model.addAttribute("contato", new Contato());
		return "contato";
	}
	
	@GetMapping("/contribua")
	public String contribua() {
		return "contribua";
	}
	
	@GetMapping("/projetossociais/artesanato")
	public String artesanato() {
		return "artesanato";
	}
	
	@GetMapping("/projetossociais/artesmarciais")
	public String artesMarciais() {
		return "artesmarciais";
	}
	
	@GetMapping("/projetossociais/futebol")
	public String futebol() {
		return "futebol";
	}
	
	@GetMapping("/projetossociais/projetoimagine")
	public String projetoImagine() {
		return "projetoimagine";
	}
	
	@GetMapping("/projetossociais/sosvidaanimal")
	public String sosVidaAnimal() {
		return "sosvidaanimal";
	}
	
	@GetMapping("/inscricao")
	public String inscricaoForm(Model model) {
		model.addAttribute("inscricao", new Inscricao());
		addCursosToModel(model);
		return "inscricao";
	}
	
	@PostMapping("/contato")
	public String processContato(@ModelAttribute("contato") @Valid Contato contato, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "contato";
		}
		contatoService.save(contato);
		model.addAttribute("mensagemSucesso", "Sua mensagem foi enviada com sucesso!");
	    model.addAttribute("contato", new Contato()); // Clean the form
	    return "contato";
	}
	
	@PostMapping("/inscricao")
	public String processInscricao(@ModelAttribute("inscricao") @Valid Inscricao inscricao, BindingResult result, Model model) {
		addCursosToModel(model);
		if (inscricao.getDataNascimento()!=null) {
			var threshold = java.time.LocalDate.now().minusYears(18);
			if (inscricao.getDataNascimento().isAfter(threshold)) {
				if (inscricao.getNomeResponsavel() == null || inscricao.getNomeResponsavel().isBlank()) {
					result.rejectValue("nomeResponsavel", null, "Nome do responsável é obrigatório para menores de idade.");
				}
				if (inscricao.getCpfResponsavel() == null || inscricao.getCpfResponsavel().isBlank()) {
					result.rejectValue("cpfResponsavel", null, "CPF do responsável é obrigatório para menores de idade.");
				}
			}
		}
		if (result.hasErrors()) {
			return "inscricao";
		}
		inscricaoService.save(inscricao);
		model.addAttribute("mensagemSucesso", "A inscrição foi realizada com sucesso!");
	    model.addAttribute("inscricao", new Inscricao()); // Clean the form
	    return "inscricao";
	}
}