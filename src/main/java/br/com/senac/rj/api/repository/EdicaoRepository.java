package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Edicao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EdicaoRepository extends JpaRepository<Edicao, String> {
    // JpaRepository<Edicao, String>
    // -> Entidade: Edicao
    // -> PK (isbn): String

    // "Encontre edições cujo 'preco' esteja entre dois valores"
    List<Edicao> findByPrecoBetween(BigDecimal precoMinimo, BigDecimal precoMaximo);

    // "Encontre edições pelo 'ano' de publicação"
    List<Edicao> findByAno(Short ano);

    // "Encontre edições de um 'livro' (navegando no objeto) e 'titulo' do livro"
    List<Edicao> findByLivroTituloContainingIgnoreCase(String tituloLivro);

    // "Encontre edições de uma 'editora' (navegando no objeto) e 'nome' da editora"
    List<Edicao> findByEditoraNomeContainingIgnoreCase(String nomeEditora);
}