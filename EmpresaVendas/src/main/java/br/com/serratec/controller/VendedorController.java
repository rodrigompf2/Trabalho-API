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
import org.springframework.web.bind.annotation.RestController;

import br.com.serratec.entity.Vendedor;

import br.com.serratec.repository.VendedorRepository;

@RestController
@RequestMapping("/vendedores")
public class VendedorController {
	
	@Autowired
	private VendedorRepository repository;
	
	@PostMapping
	public ResponseEntity<Vendedor> inserir(@RequestBody Vendedor vendedor) {
		Vendedor novo = repository.save(vendedor);
		return ResponseEntity.status(HttpStatus.CREATED).body(novo);

	}

	@GetMapping
	public ResponseEntity<List<Vendedor>> listar() {
		return ResponseEntity.ok(repository.findAll());
	}

	@GetMapping("{id}")
	public ResponseEntity<Vendedor> listarPorId(@PathVariable Long id) {
		return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());

	}
	

}
