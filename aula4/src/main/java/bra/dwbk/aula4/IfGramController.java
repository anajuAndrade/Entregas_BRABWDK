package bra.dwbk.aula4;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/post")
public class IfGramController {


    private List<IfGram> posts = new ArrayList<>();

    // @Autowired
    // private IfGram post;

    // /post somente
     @GetMapping("/listagem")
    public ResponseEntity<List<IfGram>> getPosts() {
        return ResponseEntity.ok(posts);
    }

    // /post/{id}
    @GetMapping("/descricao/{id}")
     public ResponseEntity<IfGram> getPost(@PathVariable Long id) {
        for (IfGram p : posts) {
            if (p.getId() == id) {
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/upload")
    public ResponseEntity<IfGram> criarPost(@RequestBody IfGram post) {
        post.setId(posts.size() + 1);
        post.setDataCriacao(java.time.LocalDate.now());
        posts.add(post);
        return ResponseEntity.status(201).body(post);
    }

    
    @PutMapping("/atualizacao/{id}")
    public ResponseEntity<IfGram> atualizarPost(@PathVariable int id, @RequestBody IfGram postAtualizado) {
        IfGram post = posts.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (post != null) {
            post.setTitulo(postAtualizado.getTitulo());
            post.setConteudo(postAtualizado.getConteudo());
            return ResponseEntity.ok(post);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/exclusao/{id}")
    public ResponseEntity<IfGram> deletePost(@PathVariable int id) {
        IfGram post = posts.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (post != null) {
            posts.remove(post);
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }

}