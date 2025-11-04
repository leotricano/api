package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {
    // JpaRepository<Livro, Integer>
    // -> Entidade: Livro
    // -> PK (codigo): Integer

    // "Encontre livros pelo 'titulo' (ignorando maiúsculas/minúsculas)"
    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    // "Encontre livros pelo 'ano' de publicação"
    List<Livro> findByAno(Short ano);

    // "Encontre livros pela 'lingua' (navegando no objeto) e 'descricao' da lingua"
    List<Livro> findByLinguaDescricao(String descricaoLingua);

    // "Encontre livros por um 'autor' (navegando na coleção) e 'nome' do autor"
    List<Livro> findByAutoresNomeContainingIgnoreCase(String nomeAutor);
}