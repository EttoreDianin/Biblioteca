package trabalho._0._0.Biblioteca.service;

import org.springframework.stereotype.Service;
import trabalho._0._0.Biblioteca.model.Livro;
import trabalho._0._0.Biblioteca.repository.AlmoxarifadoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final AlmoxarifadoRepository repository;

    public LivroService(AlmoxarifadoRepository repository) {
        this.repository = repository;
    }

    public Livro salvarLivro(Livro livro) {
        return repository.save(livro);
    }

    public List<Livro> listarLivros() {
        return repository.findAll();
    }

    public Optional<Livro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Livro atualizarLivro(Long id, Livro novoLivro) {
        return repository.findById(id).map(livro -> {
            livro.setTitulo(novoLivro.getTitulo());
            livro.setAutor(novoLivro.getAutor());
            livro.setAno(novoLivro.getAno());
            livro.setQuantidadeEstoque(novoLivro.getQuantidadeEstoque());
            return repository.save(livro);
        }).orElseThrow(() -> new RuntimeException("Livro não encontrado"));
    }

    public void deletarLivro(Long id) {
        repository.deleteById(id);
    }
}
