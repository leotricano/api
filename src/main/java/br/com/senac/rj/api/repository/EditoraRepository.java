package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Editora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EditoraRepository extends JpaRepository<Editora, Integer> {
    // JpaRepository<Editora, Integer>
    // -> Entidade: Editora
    // -> PK (codigo): Integer

    // "Encontre editoras cujo 'nome' contenha o texto (ignorando maiúsculas/minúsculas)"
    List<Editora> findByNomeContainingIgnoreCase(String nome);
}