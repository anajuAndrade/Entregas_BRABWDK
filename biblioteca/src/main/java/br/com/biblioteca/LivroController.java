package br.com.biblioteca;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LivroController {

    @Autowired
    LivroRepository livroRepository;

    
    @GetMapping("/livro")
    public ResponseEntity<List<Livro>> getAllBooks() {
        List livros = (List<Livro>) livroRepository.findAll();
        return ResponseEntity.ok(livros);
    }

    @PostMapping("/livro")
    public ResponseEntity<Livro> createBook(@RequestBody Livro livro) {
        Livro novoLivro = livroRepository.save(livro);
        return ResponseEntity.status(201).body(novoLivro);
    }
}