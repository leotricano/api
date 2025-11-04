package br.com.senac.rj.api.controller;

import br.com.senac.rj.api.model.Pais;
import br.com.senac.rj.api.repository.PaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/paises") // Todos os endpoints aqui começarão com /api/paises
public class PaisController {

    @Autowired // O Spring injeta a instância do repositório
    private PaisRepository paisRepository;

    // --- CREATE (Criar) ---
    // Endpoint: POST /api/paises
    @PostMapping
    public ResponseEntity<Pais> criarPais(@RequestBody Pais pais) {
        // @RequestBody converte o JSON recebido no corpo da requisição em um objeto Pais
        Pais novoPais = paisRepository.save(pais);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPais);
    }

    // --- READ (Ler Todos) ---
    // Endpoint: GET /api/paises
    @GetMapping
    public List<Pais> listarPaises() {
        return paisRepository.findAll();
    }

    // --- READ (Ler por ID) ---
    // Endpoint: GET /api/paises/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pais> buscarPaisPorId(@PathVariable Integer id) {
        // @PathVariable pega o {id} da URL e o passa como parâmetro

        Optional<Pais> pais = paisRepository.findById(id);

        if (pais.isPresent()) {
            return ResponseEntity.ok(pais.get());
        } else {
            // Retorna 404 Not Found se o país não existir
            return ResponseEntity.notFound().build();
        }
    }

    // --- UPDATE (Atualizar) ---
    // Endpoint: PUT /api/paises/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Pais> atualizarPais(@PathVariable Integer id, @RequestBody Pais paisDetalhes) {

        return paisRepository.findById(id)
                .map(paisExistente -> { // Se encontrou o país...
                    paisExistente.setDescricao(paisDetalhes.getDescricao());
                    // (Aqui você atualizaria outros campos se houvesse)

                    Pais paisAtualizado = paisRepository.save(paisExistente);
                    return ResponseEntity.ok(paisAtualizado);
                })
                .orElseGet(() -> ResponseEntity.notFound().build()); // Se não encontrou, retorna 404
    }

    // --- DELETE (Apagar) ---
    // Endpoint: DELETE /api/paises/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarPais(@PathVariable Integer id) {

        return paisRepository.findById(id)
                .map(pais -> { // Se encontrou...
                    paisRepository.delete(pais);
                    // Retorna 204 No Content, indicando sucesso mas sem corpo de resposta
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build()); // Se não encontrou, retorna 404
    }
}