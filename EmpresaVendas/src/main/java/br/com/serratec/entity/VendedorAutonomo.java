package br.com.serratec.entity;

import jakarta.persistence.Entity;




import jakarta.validation.constraints.Positive;

@Entity
public class VendedorAutonomo extends Vendedor {
	
	
	@Positive(message = "A comissão deve ser positiva.")
	private Double comissao;

	public Double getComissao() {
		return comissao;
	}

	public void setComissao(Double comissao) {
		this.comissao = comissao;
	}

	
}
