package com.maventech.elorh.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_colaboradores")
public class Colaborador {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //Auto_Increment
	private Long id;
	
	@Column(length=200)
	@NotBlank(message="O atributo nome é obrigatório")
	@Size(max=200, min=10, message = "O atributo nome deve conter no mínimo 10 e no máximo 200 caracteres")
	private String nome;
	
	@NotNull(message="O atributo data de nascimento é obrigatório")
	@Past(message = "A data de nascimento deve ser no passado.")
    @Column(nullable = false)
	private LocalDate dataNascimento;
	
	@Column(length=11, unique=true)
	@NotBlank(message="O atributo cpf é obrigatório")
	private String cpf;
	
	@Enumerated(EnumType.STRING)
	@NotNull(message="O atributo gênero é obrigatório")
    private Genero genero;
	
	@Column(length=50)
	@NotNull(message="O atributo cargo é obrigatório")
    private String cargo;
	
	@Column(precision = 8, scale = 2)  
	@NotNull(message="O atributo salário é obrigatório")
    private BigDecimal salario;
		
	@Column(nullable = false)
	@NotNull(message="O atributo data de admissão é obrigatório")
	private LocalDate dataAdmissao;
	
	@Column(nullable = true)
	private LocalDate dataDesligamento;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public BigDecimal getSalario() {
		return salario;
	}

	public void setSalario(BigDecimal salario) {
		this.salario = salario;
	}

	public LocalDate getDataAdmissao() {
		return dataAdmissao;
	}

	public void setDataAdmissao(LocalDate dataAdmissao) {
		this.dataAdmissao = dataAdmissao;
	}

	public LocalDate getDataDesligamento() {
		return dataDesligamento;
	}

	public void setDataDesligamento(LocalDate dataDesligamento) {
		this.dataDesligamento = dataDesligamento;
	}
	
	
}
