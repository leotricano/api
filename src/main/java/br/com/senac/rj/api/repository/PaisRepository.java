package br.com.senac.rj.api.repository;

import br.com.senac.rj.api.model.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Integer> {
    // JpaRepository<Pais, Integer>
    // -> Entidade que ele gerencia: Pais
    // -> Tipo da Chave Primária (codigo): Integer

    // Exemplo de método customizado (o Spring cria a query sozinho):
    // "Encontre um Pais pela sua 'descricao'"
    Optional<Pais> findByDescricao(String descricao);
}