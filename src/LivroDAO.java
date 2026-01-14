package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * LivroDAO
 * Responsável pelo acesso aos dados da entidade Livro.
 * Realiza JOIN com Titulo, Autor e Area.
 */
public class LivroDAO {

    /*
     * ============================
     * SALVAR
     * ============================
     */
    public void salvar(Livro livro) {

        String sql = """
                    INSERT INTO public.livro
                    (codigo, exemplar_biblioteca, titulo_id, autor_id, area_id)
                    VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, livro.getCodigo());
            stmt.setBoolean(2, livro.isExemplarBiblioteca());
            stmt.setInt(3, livro.getTitulo().getId());
            stmt.setInt(4, livro.getAutor().getId());
            stmt.setInt(5, livro.getArea().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar livro", e);
        }
    }

    /*
     * ============================
     * BUSCAR POR CÓDIGO
     * ============================
     */
    public Livro buscarPorCodigo(int codigo) {

        String sql = """
                    SELECT
                        l.codigo,
                        l.exemplar_biblioteca,

                        t.id        AS titulo_id,
                        t.nome      AS titulo_nome,
                        t.prazo,

                        a.id        AS autor_id,
                        a.nome      AS autor_nome,

                        ar.id        AS area_id,
                        ar.descricao AS area_descricao

                    FROM public.livro l
                    JOIN public.titulo t ON l.titulo_id = t.id
                    JOIN public.autor  a ON l.autor_id  = a.id
                    JOIN public.area  ar ON l.area_id   = ar.id
                    WHERE l.codigo = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Titulo titulo = new Titulo(
                        rs.getInt("titulo_id"),
                        rs.getString("titulo_nome"),
                        rs.getInt("prazo"));

                Autor autor = new Autor(
                        rs.getInt("autor_id"),
                        rs.getString("autor_nome"));

                Area area = new Area(
                        rs.getInt("area_id"),
                        rs.getString("area_descricao"));

                return new Livro(
                        titulo,
                        autor,
                        area,
                        rs.getInt("codigo"),
                        rs.getBoolean("exemplar_biblioteca"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar livro", e);
        }
    }

    /*
     * ============================
     * LISTAR TODOS
     * ============================
     */
    public List<Livro> listar() {

        String sql = """
                    SELECT
                        l.codigo,
                        l.exemplar_biblioteca,

                        t.id        AS titulo_id,
                        t.nome      AS titulo_nome,
                        t.prazo,

                        a.id        AS autor_id,
                        a.nome      AS autor_nome,

                        ar.id        AS area_id,
                        ar.descricao AS area_descricao

                    FROM public.livro l
                    JOIN public.titulo t ON l.titulo_id = t.id
                    JOIN public.autor  a ON l.autor_id  = a.id
                    JOIN public.area  ar ON l.area_id   = ar.id
                """;

        List<Livro> livros = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Titulo titulo = new Titulo(
                        rs.getInt("titulo_id"),
                        rs.getString("titulo_nome"),
                        rs.getInt("prazo"));

                Autor autor = new Autor(
                        rs.getInt("autor_id"),
                        rs.getString("autor_nome"));

                Area area = new Area(
                        rs.getInt("area_id"),
                        rs.getString("area_descricao"));

                Livro livro = new Livro(
                        titulo,
                        autor,
                        area,
                        rs.getInt("codigo"),
                        rs.getBoolean("exemplar_biblioteca"));

                livros.add(livro);
            }

            return livros;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar livros", e);
        }
    }

    /*
     * ============================
     * REMOVER
     * ============================
     */
    public void remover(int codigo) {

        String sql = "DELETE FROM public.livro WHERE codigo = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover livro", e);
        }
    }
}