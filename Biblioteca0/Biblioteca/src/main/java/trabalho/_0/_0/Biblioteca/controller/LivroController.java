package trabalho._0._0.Biblioteca.controller;

import org.springframework.web.bind.annotation.*;
import trabalho._0._0.Biblioteca.model.Livro;
import trabalho._0._0.Biblioteca.service.LivroService;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro) {
        return service.salvarLivro(livro);
    }

    @GetMapping
    public List<Livro> listar() {
        return service.listarLivros();
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id).orElseThrow(() -> new RuntimeException("Livro não encontrado"));
    }

    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livro) {
        return service.atualizarLivro(id, livro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletarLivro(id);
    }
}
