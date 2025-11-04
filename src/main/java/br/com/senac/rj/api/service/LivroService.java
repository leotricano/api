package br.com.senac.rj.api.service;

import br.com.senac.rj.api.model.Livro;
import br.com.senac.rj.api.repository.LivroRepository;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarLivros() {
        return this.livroRepository.findAll();
    }

    public Livro incluirLivro(Livro livro) {
        return this.livroRepository.save(livro);
    }

    public Optional<Livro> buscarLivroPorCodigo(Long codigo) {
        return this.livroRepository.findById(Math.toIntExact(codigo));
    }

    public void excluirLivro(Long codigo) {
        this.livroRepository.deleteById(Math.toIntExact(codigo));
    }

    public Livro atualizarLivro(Long codigo, Livro livroAtualizado) {
        return null;
    }

}
