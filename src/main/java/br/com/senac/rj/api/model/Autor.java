package br.com.senac.rj.api.model;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;

    @Column(name = "nome", unique = true)
    private String nome;

    
    @Column(name = "datanascimento")
    private LocalDate dataNascimento; // 'date' SQL mapeia para LocalDate

    
    @Column(name = "notabiografica")
    private String notaBiografica;

    
    @Column(name = "sexo")
    private char sexo; // 'char(1)' SQL mapeia para 'char' Java

    // Relacionamento com Pais
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pais_codigo") // Coluna FK na tabela 'autores'
    private Pais pais;

    // Lado Inverso do Muitos-para-Muitos
    // "mappedBy = "autores"" diz que a entidade 'Livro'
    // gerencia a tabela de junção.
    @ManyToMany(mappedBy = "autores")
    private Set<Livro> livros;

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

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getNotaBiografica() {
        return notaBiografica;
    }

    public void setNotaBiografica(String notaBiografica) {
        this.notaBiografica = notaBiografica;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }
}
