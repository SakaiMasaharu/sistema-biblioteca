package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * AutorDAO
 * Responsável pelo acesso aos dados da entidade Autor.
 * Aplica o padrão DAO utilizando JDBC.
 */
public class AutorDAO {

    /*
     * Salva um novo autor no banco de dados.
     * O ID gerado é atribuído ao objeto Autor.
     */
    public void salvar(Autor autor) {
        String sql = "INSERT INTO autor (nome) VALUES (?) RETURNING id";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, autor.getNome());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                autor.setId(rs.getInt("id"));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar autor", e);
        }
    }

    /*
     * Verifica se já existe um autor com o nome informado.
     */
    public boolean existePorNome(String nome) {
        String sql = "SELECT 1 FROM autor WHERE nome = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar autor", e);
        }
    }

    /*
     * Busca um autor pelo nome.
     */
    public Autor buscarPorNome(String nome) {
        String sql = "SELECT id, nome FROM autor WHERE nome = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Autor(
                        rs.getInt("id"),
                        rs.getString("nome"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar autor por nome", e);
        }
    }

    /*
     * Busca um autor pelo ID.
     */
    public Autor buscarPorId(int id) {
        String sql = "SELECT id, nome FROM autor WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Autor(
                        rs.getInt("id"),
                        rs.getString("nome"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar autor por id", e);
        }
    }

    /*
     * Lista todos os autores cadastrados.
     */
    public List<Autor> listar() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT id, nome FROM autor";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                autores.add(new Autor(
                        rs.getInt("id"),
                        rs.getString("nome")));
            }

            return autores;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar autores", e);
        }
    }

    /*
     * Remove um autor pelo ID.
     */
    public void remover(int id) {
        String sql = "DELETE FROM autor WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover autor", e);
        }
    }
}