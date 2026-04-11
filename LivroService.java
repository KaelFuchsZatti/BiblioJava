import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LivroService {

    private List<Livro> acervo = new ArrayList<>();

    public void cadastrar(Livro novoLivro) throws Exception {

        if (novoLivro == null)
            throw new Exception("Objeto nulo");

        // Validação do título
        if (novoLivro.getTitulo() == null || novoLivro.getTitulo().isEmpty())
            throw new Exception("Título inválido!");
        novoLivro.setTitulo(novoLivro.getTitulo().trim().toUpperCase());

        // ✅ Validação do autor
        if (novoLivro.getAutor() == null || novoLivro.getAutor().isEmpty())
            throw new Exception("Autor inválido!");
        novoLivro.setAutor(novoLivro.getAutor().trim().toUpperCase());

        // Validação do ano
        if (novoLivro.getAnoPublicacao() < 1
                || novoLivro.getAnoPublicacao() > LocalDate.now().getYear())
            throw new Exception("Ano de publicação inválido");

        // Validação de duplicidade
        for (Livro livro : acervo) {
            if (livro.getTitulo().equalsIgnoreCase(novoLivro.getTitulo())
                    && livro.getAutor().equalsIgnoreCase(novoLivro.getAutor())
                    && livro.getAnoPublicacao() == novoLivro.getAnoPublicacao())
                throw new Exception("Já existe livro cadastrado com este Título, Autor e Ano de publicação");
        }

        acervo.add(novoLivro);
    }

    public List<Livro> listar() {
        return acervo;
    }

    public List<Livro> pesquisar(String titulo) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        titulo = titulo.toUpperCase();

        for (Livro livro : acervo) {
            if (livro.getTitulo().contains(titulo))
                livrosEncontrados.add(livro);
        }
        return livrosEncontrados;
    }

    // Remover livro por índice
    public void remover(int index) throws Exception {
        if (index < 0 || index >= acervo.size()) {
            throw new Exception("Índice inválido");
        }
        acervo.remove(index);
    }

    // Editar livro
    public void editar(int index, Livro livroAtualizado) throws Exception {
        if (index < 0 || index >= acervo.size()) {
            throw new Exception("Índice inválido");
        }

        if (livroAtualizado == null)
            throw new Exception("Livro inválido");

        // Validação do título
        if (livroAtualizado.getTitulo() == null || livroAtualizado.getTitulo().isEmpty())
            throw new Exception("Título inválido!");
        livroAtualizado.setTitulo(livroAtualizado.getTitulo().trim().toUpperCase());

        // ✅ Validação do autor
        if (livroAtualizado.getAutor() == null || livroAtualizado.getAutor().isEmpty())
            throw new Exception("Autor inválido!");
        livroAtualizado.setAutor(livroAtualizado.getAutor().trim().toUpperCase());

        // Validação do ano
        if (livroAtualizado.getAnoPublicacao() < 1
                || livroAtualizado.getAnoPublicacao() > LocalDate.now().getYear())
            throw new Exception("Ano inválido");

        acervo.set(index, livroAtualizado);
    }

    // Pesquisa por autor
    public List<Livro> pesquisarPorAutor(String autor) {
        List<Livro> resultado = new ArrayList<>();
        autor = autor.toUpperCase();

        for (Livro livro : acervo) {
            if (livro.getAutor().toUpperCase().contains(autor)) {
                resultado.add(livro);
            }
        }
        return resultado;
    }

    // Pesquisa por ano
    public List<Livro> pesquisarPorAno(int ano) {
        List<Livro> resultado = new ArrayList<>();

        for (Livro livro : acervo) {
            if (livro.getAnoPublicacao() == ano) {
                resultado.add(livro);
            }
        }
        return resultado;
    }

    // Ordenar por título
    public List<Livro> listarOrdenado() {
        acervo.sort((a, b) -> a.getTitulo().compareTo(b.getTitulo()));
        return acervo;
    }
}