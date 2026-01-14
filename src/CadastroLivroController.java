package src;

import java.util.List;

/*
 * CadastroLivroController
 * Controller responsável pelo Caso de Uso: Cadastrar Livro.
 * Coordena a criação e persistência de Livro, Titulo, Autor e Area.
 */
public class CadastroLivroController {

    private LivroDAO livroDAO;
    private TituloDAO tituloDAO;
    private AutorDAO autorDAO;
    private AreaDAO areaDAO;

    public CadastroLivroController() {
        this.livroDAO = new LivroDAO();
        this.tituloDAO = new TituloDAO();
        this.autorDAO = new AutorDAO();
        this.areaDAO = new AreaDAO();
    }

    /*
     * Cadastra um novo livro no sistema.
     *
     * @param codigo Código identificador do livro
     * 
     * @param nomeTitulo Nome do título
     * 
     * @param prazo Prazo de devolução em dias
     * 
     * @param nomeAutor Nome do autor
     * 
     * @param descricaoArea Descrição da área
     * 
     * @param exemplarBiblioteca Indica se o livro é exemplar único da biblioteca
     */
    public void cadastrarLivro(
            int codigo,
            String nomeTitulo,
            int prazo,
            String nomeAutor,
            String descricaoArea,
            boolean exemplarBiblioteca) {

        /* ===== TÍTULO ===== */
        Titulo titulo;
        if (tituloDAO.existePorNome(nomeTitulo)) {
            titulo = tituloDAO.buscarPorNome(nomeTitulo);
        } else {
            titulo = new Titulo(nomeTitulo, prazo);
            tituloDAO.salvar(titulo);
        }

        /* ===== AUTOR ===== */
        Autor autor;
        if (autorDAO.existePorNome(nomeAutor)) {
            autor = autorDAO.buscarPorNome(nomeAutor);
        } else {
            autor = new Autor(nomeAutor);
            autorDAO.salvar(autor);
        }

        /* ===== ÁREA ===== */
        Area area;
        if (areaDAO.existePorDescricao(descricaoArea)) {
            area = areaDAO.buscarPorDescricao(descricaoArea);
        } else {
            area = new Area(descricaoArea);
            areaDAO.salvar(area);
        }

        /* ===== LIVRO ===== */
        Livro livro = new Livro(
                titulo,
                autor,
                area,
                codigo,
                exemplarBiblioteca);

        livroDAO.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return livroDAO.listar();
    }

}