package br.com.senac.rj.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "edicoes")
public class Edicao {

    @Id // O ISBN é a Chave Primária
    @Column(name = "isbn", length = 13)
    private String isbn;

    @Column(name = "preco", precision = 6, scale = 2)
    private BigDecimal preco; // 'decimal(6, 2)' mapeia para BigDecimal

    @Column(name = "ano")
    private Short ano; // 'smallint'

    @Column(name = "numeropaginas")
    private Short numeroPaginas; // 'smallint'

    @Column(name = "quantidadeestoque")
    private Short quantidadeEstoque; // 'smallint'

    // Relacionamento com Editora
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "editora_codigo") // Coluna FK em 'edicoes'
    private Editora editora;

    // Relacionamento com Livro
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livro_codigo") // Coluna FK em 'edicoes'
    private Livro livro;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Short getAno() {
        return ano;
    }

    public void setAno(Short ano) {
        this.ano = ano;
    }

    public Short getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(Short numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public Short getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Short quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }
}