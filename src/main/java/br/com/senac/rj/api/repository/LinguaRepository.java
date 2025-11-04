package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Lingua;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LinguaRepository extends JpaRepository<Lingua, Integer> {
    // JpaRepository<Lingua, Integer>
    // -> Entidade: Lingua
    // -> PK (codigo): Integer

    // "Encontre uma Lingua pela sua 'descricao'"
    Optional<Lingua> findByDescricao(String descricao);
}