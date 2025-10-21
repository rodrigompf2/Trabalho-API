package br.com.serratec.entity;

import java.util.List;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")

//   faz a mudança do tipo
@JsonSubTypes({ @JsonSubTypes.Type(value = VendedorAutonomo.class, name = "autonomo"),
@JsonSubTypes.Type(value = VendedorProfissional.class, name = "profissional") })

public class Vendedor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O campo nome não pode ser nulo!")
	private String nome;

	@NotBlank
	@Email
	private String email;

	@Min(value = 1412, message = "O Salario não pode ser menor que o minimo!")
	private Double salario;

	@OneToMany(mappedBy = "vendedor")
	@JsonManagedReference
	private List<LancamentoVendas> lancamentos;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}

	public List<LancamentoVendas> getLancamentos() {
		return lancamentos;
	}

	public void setLancamentos(List<LancamentoVendas> lancamentos) {
		this.lancamentos = lancamentos;
	}

}
