package com.cloudtech.biblioteca;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class LivroController {

    private final List<Livro> livros = new ArrayList<>(List.of(
            new Livro(1L, "Clean Code", "Robert C. Martin", "Alta Books", 2009, "Programacao", "DISPONIVEL"),
            new Livro(2L, "Engenharia de Software", "Ian Sommerville", "Pearson", 2018, "Arquitetura", "EMPRESTADO")
    ));
    private long proximoId = 3L;

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "sistema", "Biblioteca CloudTech Solutions",
                "status", "online"
        );
    }

    @GetMapping("/livros")
    public List<Livro> listarLivros() {
        return livros;
    }

    @GetMapping("/livros/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        return livros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/livros/cadastrar")
    public ResponseEntity<Livro> cadastrar(@RequestBody Livro novoLivro) {
        novoLivro.setId(proximoId++);
        if (novoLivro.getStatus() == null || novoLivro.getStatus().isBlank()) {
            novoLivro.setStatus("DISPONIVEL");
        }
        livros.add(novoLivro);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoLivro);
    }

    @PutMapping("/livros/alterar/{id}")
    public ResponseEntity<Livro> alterar(@PathVariable Long id, @RequestBody Livro dadosAtualizados) {
        for (Livro livro : livros) {
            if (livro.getId().equals(id)) {
                if (dadosAtualizados.getTitulo() != null) livro.setTitulo(dadosAtualizados.getTitulo());
                if (dadosAtualizados.getAutor() != null) livro.setAutor(dadosAtualizados.getAutor());
                if (dadosAtualizados.getEditora() != null) livro.setEditora(dadosAtualizados.getEditora());
                if (dadosAtualizados.getAno() != null && dadosAtualizados.getAno() != 0) livro.setAno(dadosAtualizados.getAno());
                if (dadosAtualizados.getCategoria() != null) livro.setCategoria(dadosAtualizados.getCategoria());
                if (dadosAtualizados.getStatus() != null) livro.setStatus(dadosAtualizados.getStatus());
                return ResponseEntity.ok(livro);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/documentacao")
    public Map<String, Object> documentacao() {
        return Map.of(
                "api", "Biblioteca REST API",
                "endpoints", List.of(
                        "GET /",
                        "GET /livros",
                        "GET /livros/{id}",
                        "POST /livros/cadastrar",
                        "PUT /livros/alterar/{id}",
                        "GET /documentacao"
                )
        );
    }
}