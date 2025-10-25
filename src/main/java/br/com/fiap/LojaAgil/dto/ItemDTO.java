package br.com.fiap.LojaAgil.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ItemDTO {
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal valorUnitario;
    private Integer quantidadeEstoque;
    private String unidadeMedida;
    private CategoriaDTO categoria;
    private LocalDateTime dataCriacao;

    public ItemDTO() {}

    public ItemDTO(Long id, String nome, String descricao, BigDecimal valorUnitario,
                   Integer quantidadeEstoque, String unidadeMedida, CategoriaDTO categoria,
                   LocalDateTime dataCriacao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.quantidadeEstoque = quantidadeEstoque;
        this.unidadeMedida = unidadeMedida;
        this.categoria = categoria;
        this.dataCriacao = dataCriacao;
    }

    public Long getId() {
        return id;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
