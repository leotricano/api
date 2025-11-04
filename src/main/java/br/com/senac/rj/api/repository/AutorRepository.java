package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Integer> {
    // JpaRepository<Autor, Integer>
    // -> Entidade: Autor
    // -> PK (codigo): Integer

    // "Encontre autores pelo 'nome' (ignorando maiúsculas/minúsculas)"
    List<Autor> findByNomeContainingIgnoreCase(String nome);

    // "Encontre autores pelo 'pais' (navegando no objeto) e pela 'descricao' do país"
    List<Autor> findByPaisDescricao(String descricaoPais);

    // "Encontre autores pelo 'sexo'"
    List<Autor> findBySexo(char sexo);
}