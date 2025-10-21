package br.com.serratec.service;



import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import br.com.serratec.dto.LancamentoVendasRequestDTO;
import br.com.serratec.dto.LancamentoVendasResponseDTO;

import br.com.serratec.entity.LancamentoVendas;

import br.com.serratec.repository.LancamentoVendasRepository;
import br.com.serratec.repository.VendedorRepository;
import jakarta.transaction.Transactional;

@Service
public class LancamentoVendasService {

	@Autowired
	private LancamentoVendasRepository repository;

	@Autowired
	private VendedorRepository vendedorRepository;

	public List<LancamentoVendas> listar() {
		return repository.findAll();

	}

	public LancamentoVendasResponseDTO buscarPorId(Long id) {
		LancamentoVendas lancamentoEntity = repository.getById(id);
		return LancamentoVendasResponseDTO.fromEntity(lancamentoEntity);

	}

	@Transactional
	public LancamentoVendasResponseDTO inserirLancamento(LancamentoVendasRequestDTO lancamento) {
		if (lancamento.getVendedorId() == null) {
			throw new IllegalArgumentException("O ID do vendedor não pode ser nulo.");
		}
		LancamentoVendas l = new LancamentoVendas();
		l.setData(lancamento.getData());
		l.setValor(lancamento.getValor());
		l.setVendedor(vendedorRepository.getById(lancamento.getVendedorId()));
		
		repository.save(l);

		return LancamentoVendasResponseDTO.fromEntity(l);
	}

}
