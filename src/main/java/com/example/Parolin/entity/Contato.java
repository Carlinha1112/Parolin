package com.example.Parolin.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="CONTATO")
public class Contato extends AbstractEntity<Long>{
	
	@Column(name = "data", nullable = false, updatable = false)
	private LocalDate data;
	
	@NotBlank(message="O nome é obrigatório.")
	@Size(min=4, max=60, message="O nome deve conter no mínimo {min} caracteres.")
	@Column(name="nome", nullable=false, length=60)
	private String nome;

	@NotBlank(message="O email é obrigatório.")
	@Email(message="O formato do email é inválido.")
	@Column(name = "email", nullable = false, length = 150)
	private String email;
	
	@NotBlank(message = "O telefone é obrigatório")
	@Column(name = "telefone", nullable = false, length = 20)
	private String telefone;
	
	@NotBlank(message="A mensagem é obrigatória.")
	@Column(name="mensagem", nullable=false, length=500)
	private String mensagem;
	
	public LocalDate getData() {
		return data;
	}
	public void setData(LocalDate data) {
		this.data = data;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getMensagem() {
		return mensagem;
	}
	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
	@PrePersist
	protected void onCreate() {
		this.data = LocalDate.now();
	}
}
