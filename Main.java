import java.util.List;

LivroService service = new LivroService();

void main() {
    String menu = """
            ===== SysBiblio =====
            1 - Cadastrar Livro
            2 - Listar Livros
            3 - Pesquisar por Título
            4 - Remover Livro
            5 - Editar Livro
            6 - Pesquisar por Autor
            7 - Pesquisar por Ano
            0 - Sair
            """;

    int opcao;
    do {
        IO.println(menu);
        opcao = Input.scanInt("Digite uma opção: ");
        try {
            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> pesquisar();
                case 4 -> remover();
                case 5 -> editar();
                case 6 -> pesquisarAutor();
                case 7 -> pesquisarAno();
                case 0 -> IO.println("Até breve!!!");
                default -> IO.println("Opção Inválida");
            }
        } catch (Exception e) {
            IO.println("ERRO: " + e.getMessage());
        }
        IO.readln("Pressione Enter para continuar...");
    } while (opcao != 0);
}

void cadastrar() throws Exception {
    String titulo = Input.scanString("Digite o título do livro: ");
    String autor = Input.scanString("Digite o autor do livro: ");
    int anoPublicacao = Input.scanInt("Digite o ano de publicação do livro: ");
    int numeroPaginas = Input.scanInt("Digite o número de páginas do livro: ");

    Livro novoLivro = new Livro(titulo, autor, anoPublicacao, numeroPaginas);

    service.cadastrar(novoLivro);

    IO.println("Livro cadastrado com sucesso!!!");
}

void listar() {
    List<Livro> livros = service.listar();
    imprimirLista(livros);
}

void pesquisar() {
    String pesquisa = Input.scanString("Digite parte do título: ");
    List<Livro> livros = service.pesquisar(pesquisa);
    imprimirLista(livros);
}

void remover() throws Exception {
    List<Livro> livros = service.listar();
    imprimirLista(livros);

    int index = Input.scanInt("Digite o número do livro para remover: ") - 1;

    service.remover(index);

    IO.println("Livro removido com sucesso!");
}

void editar() throws Exception {
    List<Livro> livros = service.listar();
    imprimirLista(livros);

    int index = Input.scanInt("Digite o número do livro para editar: ") - 1;

    String titulo = Input.scanString("Novo título: ");
    String autor = Input.scanString("Novo autor: ");
    int ano = Input.scanInt("Novo ano: ");
    int paginas = Input.scanInt("Novas páginas: ");

    Livro livroAtualizado = new Livro(titulo, autor, ano, paginas);

    service.editar(index, livroAtualizado);

    IO.println("Livro atualizado com sucesso!");
}

void pesquisarAutor() {
    String autor = Input.scanString("Digite o autor: ");
    List<Livro> livros = service.pesquisarPorAutor(autor);
    imprimirLista(livros);
}

void pesquisarAno() {
    int ano = Input.scanInt("Digite o ano: ");
    List<Livro> livros = service.pesquisarPorAno(ano);
    imprimirLista(livros);
}

void imprimirLista(List<Livro> livros) {
    if (livros.isEmpty()) {
        IO.println("Nenhum livro encontrado.");
        return;
    }

    int i = 1;
    for (Livro livro : livros) {
        IO.println(i++ + " - " + livro);
    }
}