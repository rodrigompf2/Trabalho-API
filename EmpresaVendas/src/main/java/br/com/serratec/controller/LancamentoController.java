package br.com.serratec.controller;

import java.util.List;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.serratec.dto.LancamentoVendasRequestDTO;
import br.com.serratec.dto.LancamentoVendasResponseDTO;
import br.com.serratec.entity.LancamentoVendas;
import br.com.serratec.service.LancamentoVendasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("lancamentos")
public class LancamentoController {

	@Autowired
	private LancamentoVendasService service;

	@GetMapping
	public List<LancamentoVendas> listar() {
		return service.listar();
	}

	@GetMapping("{id}")
	public ResponseEntity<LancamentoVendasResponseDTO> listarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(service.buscarPorId(id));

	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<LancamentoVendasResponseDTO> inserirLancamento(@Valid @RequestBody LancamentoVendasRequestDTO lancamento) {
        return ResponseEntity.ok(service.inserirLancamento(lancamento));
	}

}
