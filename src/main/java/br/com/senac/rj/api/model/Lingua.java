package br.com.senac.rj.api.model;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "linguas")
public class Lingua {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    
    @Column(name = "descricao")
    private String descricao;

    // Lado Inverso: Uma língua pode ter muitos livros.
    @OneToMany(mappedBy = "lingua")
    private Set<Livro> livros;

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<Livro> getLivros() {
        return livros;
    }

    public void setLivros(Set<Livro> livros) {
        this.livros = livros;
    }
}
