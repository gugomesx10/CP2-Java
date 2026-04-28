package fiap.com.br.cp2.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class BrinquedoDTO {
    private Long id;

    @NotBlank(message = "o nome do brinquedo é obrigatório")
    @Size(min = 2, max = 100, message = "o nome deve ter entre 2 a 100 caracteres")
    private String nome;

    @NotBlank(message = "o tipo do brinquedo é obrigatório")
    @Size(min = 2, max = 50, message = "O tipo deve ter entre 2 a 50 caracteres")
    private String tipo;

    @NotNull(message = "a classificação do brinquedo é obrigatória")
    @Min(value = 0, message = "A classificação mínima é de 0 anos")
    @Max(value = 14, message = "A classificação máxima é de 14 anos")
    private Integer classificacao;

    @NotBlank(message = "O tamanho do brinquedo é obrigatório.")
    @Size(min = 2, max = 20, message = "O tamanho deve ter entre 2 e 20 caracteres.")
    private String tamanho;

    @NotNull(message = "O preço é obrigatório")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
    private BigDecimal preco;


    public BrinquedoDTO() {
    }

    public BrinquedoDTO(Long id, String nome, String tipo, Integer classificacao, String tamanho, BigDecimal preco) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.classificacao = classificacao;
        this.tamanho =  tamanho;
        this.preco = preco;
    }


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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(Integer classificacao) {
        this.classificacao = classificacao;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }
}
