package br.com.senac.rj.api.model;
import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "editoras")
public class Editora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    @Column(name = "nome")
    private String nome;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "telefone")
    private String telefone;

    // Lado Inverso: Uma editora pode ter muitas edições.
    @OneToMany(mappedBy = "editora")
    private Set<Edicao> edicoes;

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Set<Edicao> getEdicoes() {
        return edicoes;
    }

    public void setEdicoes(Set<Edicao> edicoes) {
        this.edicoes = edicoes;
    }
}
