package br.com.senac.rj.api.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo; // 'serial'

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "ano")
    private Short ano; // 'smallint'

    // Relacionamento com Lingua
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lingua_codigo") // Coluna FK em 'livros'
    private Lingua lingua;

    // Relacionamento Muitos-para-Muitos com Autor
    // Este é o "lado dono" do relacionamento.
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "autores_livros", // Nome da tabela de junção
            joinColumns = @JoinColumn(name = "livro_codigo"), // Chave desta entidade (Livro)
            inverseJoinColumns = @JoinColumn(name = "autor_codigo") // Chave da outra entidade (Autor)
    )
    private Set<Autor> autores;

    // Lado Inverso: Um livro pode ter muitas edições.
    @OneToMany(mappedBy = "livro")
    private Set<Edicao> edicoes;

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Short getAno() {
        return ano;
    }

    public void setAno(Short ano) {
        this.ano = ano;
    }

    public Lingua getLingua() {
        return lingua;
    }

    public void setLingua(Lingua lingua) {
        this.lingua = lingua;
    }

    public Set<Autor> getAutores() {
        return autores;
    }

    public void setAutores(Set<Autor> autores) {
        this.autores = autores;
    }

    public Set<Edicao> getEdicoes() {
        return edicoes;
    }

    public void setEdicoes(Set<Edicao> edicoes) {
        this.edicoes = edicoes;
    }
}