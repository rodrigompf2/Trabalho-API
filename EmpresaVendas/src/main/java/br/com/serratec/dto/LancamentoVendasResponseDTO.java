package br.com.serratec.dto;

import java.time.LocalDate;


import br.com.serratec.entity.LancamentoVendas;

public record LancamentoVendasResponseDTO(LocalDate dataVenda, Double valorVenda, String vendedorNome) {
    public static LancamentoVendasResponseDTO fromEntity(LancamentoVendas l) {
        return new LancamentoVendasResponseDTO(l.getData(), l.getValor(), l.getVendedor().getNome());
    }
    
    
}