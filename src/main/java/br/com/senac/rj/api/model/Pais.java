package br.com.senac.rj.api.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity // Marca esta classe como uma entidade JPA
@Table(name = "paises")
public class Pais {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;


    @Column(name = "descricao")
    private String descricao;

    // Lado Inverso: Um país pode ter muitos autores.
    // "mappedBy = "pais"" informa ao JPA que a entidade 'Autor'
    // tem um campo chamado 'pais' que gerencia este relacionamento.
    @OneToMany(mappedBy = "pais")
    private Set<Autor> autores;


    public Pais() {
    }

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

    public Set<Autor> getAutores() {
        return autores;
    }

    public void setAutores(Set<Autor> autores) {
        this.autores = autores;
    }
}


