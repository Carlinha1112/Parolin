package com.example.Parolin.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name="INSCRICAO")
public class Inscricao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Curso
	@NotNull(message = "O curso é obrigatório")
	private String curso;

	// Dados do Aluno
	@NotBlank(message = "O nome do aluno é obrigatório")
	@Column(name = "nome_aluno", nullable = false, length = 60)
	private String nomeAluno;

	@NotNull(message = "A data de nascimento é obrigatória")
	@Column(name = "data_nascimento", nullable = false)
	private LocalDate dataNascimento;

	@NotBlank(message = "O CPF do aluno é obrigatório")
	@Pattern(regexp = "\\d{11}", message = "O CPF deve conter 11 dígitos numéricos")
	@Column(name = "cpf_aluno", nullable = false, length = 11)
	private String cpfAluno;

	@NotBlank(message = "O telefone é obrigatório")
	@Column(name = "telefone", nullable = false, length = 20)
	private String telefone;

	@NotBlank(message = "O endereço é obrigatório")
	@Column(name = "endereco", nullable = false)
	private String endereco;

	@NotBlank(message = "O email é obrigatório")
	@Email(message = "Formato de email inválido")
	@Column(name = "email", nullable = false, length = 150)
	private String email;

	// Dados do Responsável (obrigatórios apenas se aluno for menor)
	@Column(name = "nome_responsavel")
	private String nomeResponsavel;

	@Column(name = "cpf_responsavel", length = 11)
	private String cpfResponsavel;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getNomeAluno() {
		return nomeAluno;
	}

	public void setNomeAluno(String nomeAluno) {
		this.nomeAluno = nomeAluno;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCpfAluno() {
		return cpfAluno;
	}

	public void setCpfAluno(String cpfAluno) {
		this.cpfAluno = cpfAluno;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNomeResponsavel() {
		return nomeResponsavel;
	}

	public void setNomeResponsavel(String nomeResponsavel) {
		this.nomeResponsavel = nomeResponsavel;
	}

	public String getCpfResponsavel() {
		return cpfResponsavel;
	}

	public void setCpfResponsavel(String cpfResponsavel) {
	this.cpfResponsavel = cpfResponsavel;
	}
}