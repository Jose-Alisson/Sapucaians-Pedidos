package br.sapucaians.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PixCobrancaRequest {
    private String txid;
    private String nome;
    private String cpf;
    private BigDecimal valor;
    private String descricao;
}
