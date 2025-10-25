package br.com.fiap.LojaAgil.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ItemRequestDTO {

    @NotBlank(message = "Nome do item é obrigatório")
    private String nome;

    private String descricao;

    @NotNull(message = "Valor unitário é obrigatório")
    @DecimalMin(value = "0.0", inclusive = true, message = "Valor unitário deve ser maior ou igual a zero")
    private BigDecimal valorUnitario;

    @NotNull(message = "Quantidade em estoque é obrigatória")
    @Min(value = 0, message = "Quantidade em estoque deve ser maior ou igual a zero")
    private Integer quantidadeEstoque;

    @NotBlank(message = "Unidade de medida é obrigatória")
    private String unidadeMedida;

    @NotNull(message = "Categoria é obrigatória")
    private Long categoriaId;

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

    public Long getCategoriaId() {
        return categoriaId;
    }
    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }
}
