package fiap.com.br.cp2.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "TDS_TB_BRINQUEDO")
public class Brinquedo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "brinquedo_seq")
    @SequenceGenerator(name = "brinquedo_seq", sequenceName ="SEQ_BRINQUEDOS", allocationSize = 1)
    @Column(name = "ID_BRINQUEDO")
    private Long id;

    @Column(name = "NM_BRINQUEDO", nullable = false, length = 100)
    private String nome;

    @Column(name = "TP_BRINQUEDO", nullable = false, length = 50)
    private String tipo;

    @Column(name = "NR_ClASSIFICACAO", nullable = false)
    private Integer classificacao;

    @Column(name = "DS_TAMANHO", nullable = false, length = 20)
    private String tamanho;

    @Column(name = "VL_PRECO", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;


    public Brinquedo() {
    }

    public Brinquedo(Long id, String nome, String tipo, Integer classificacao, String tamanho, BigDecimal preco) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.classificacao = classificacao;
        this.tamanho = tamanho;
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
