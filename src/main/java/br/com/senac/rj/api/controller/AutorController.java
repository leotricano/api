package br.com.senac.rj.api.controller;

import br.com.senac.rj.api.model.Autor;
import br.com.senac.rj.api.model.Pais;
import br.com.senac.rj.api.repository.AutorRepository;
import br.com.senac.rj.api.repository.PaisRepository; // Importe o repositório de Pais!
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private PaisRepository paisRepository; // Precisamos dele para associar o país

    // --- READ (Ler Todos) ---
    // Endpoint: GET /api/autores
    @GetMapping
    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    // --- READ (Ler por ID) ---
    // Endpoint: GET /api/autores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Autor> buscarAutorPorId(@PathVariable Integer id) {
        return autorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // --- CREATE (Criar) ---
    // Endpoint: POST /api/autores
    // O JSON enviado deve ser algo como:
    // {
    //   "nome": "Joana Fonseca",
    //   "dataNascimento": "1950-10-29",
    //   "notaBiografica": "Grande escritor",
    //   "sexo": "F",
    //   "pais": { "codigo": 1 }  <-- BASTA ENVIAR O ID DO PAÍS!
    // }
    @PostMapping
    public ResponseEntity<Autor> criarAutor(@RequestBody Autor autor) {
        // O Spring/JPA é inteligente. Se o objeto 'pais' dentro de 'autor'
        // tiver apenas o 'codigo', ele entende que é uma associação.
        // Para garantir, podemos buscar o país e associá-lo:

        if (autor.getPais() != null && autor.getPais().getCodigo() != null) {
            Optional<Pais> pais = paisRepository.findById(autor.getPais().getCodigo());
            if (pais.isEmpty()) {
                // Retorna 400 Bad Request se o ID do país não existir
                return ResponseEntity.badRequest().build();
            }
            autor.setPais(pais.get()); // Associa o objeto Pais completo
        }

        Autor novoAutor = autorRepository.save(autor);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoAutor);
    }

    // --- UPDATE (Atualizar) ---
    // Endpoint: PUT /api/autores/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Autor> atualizarAutor(@PathVariable Integer id, @RequestBody Autor autorDetalhes) {

        return autorRepository.findById(id)
                .map(autorExistente -> {

                    // Atualiza os campos simples
                    autorExistente.setNome(autorDetalhes.getNome());
                    autorExistente.setDataNascimento(autorDetalhes.getDataNascimento());
                    autorExistente.setNotaBiografica(autorDetalhes.getNotaBiografica());
                    autorExistente.setSexo(autorDetalhes.getSexo());

                    // Atualiza o relacionamento (País)
                    if (autorDetalhes.getPais() != null && autorDetalhes.getPais().getCodigo() != null) {
                        Optional<Pais> pais = paisRepository.findById(autorDetalhes.getPais().getCodigo());
                        // Se o país não for encontrado, podemos decidir não atualizar ou retornar erro.
                        // Aqui, estamos associando o novo país.
                        pais.ifPresent(autorExistente::setPais);
                    } else {
                        autorExistente.setPais(null); // Permite desassociar o país
                    }

                    Autor autorAtualizado = autorRepository.save(autorExistente);
                    return ResponseEntity.ok(autorAtualizado);
                })
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404 se o autor não existir
    }

    // --- DELETE (Apagar) ---
    // Endpoint: DELETE /api/autores/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarAutor(@PathVariable Integer id) {
        return autorRepository.findById(id)
                .map(autor -> {
                    autorRepository.delete(autor);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}