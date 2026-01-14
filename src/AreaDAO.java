package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * AreaDAO
 * Responsável pelo acesso aos dados da entidade Area.
 * Aplica o padrão DAO utilizando JDBC.
 */
public class AreaDAO {

    /*
     * Salva uma nova área no banco de dados.
     * O ID gerado é atribuído ao objeto Area.
     */
    public void salvar(Area area) {
        String sql = "INSERT INTO area (descricao) VALUES (?) RETURNING id";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, area.getDescricao());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                area.setId(rs.getInt("id"));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar área", e);
        }
    }

    /*
     * Verifica se já existe uma área com a descrição informada.
     */
    public boolean existePorDescricao(String descricao) {
        String sql = "SELECT 1 FROM area WHERE descricao = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, descricao);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar área", e);
        }
    }

    /*
     * Busca uma área pela descrição.
     */
    public Area buscarPorDescricao(String descricao) {
        String sql = "SELECT id, descricao FROM area WHERE descricao = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, descricao);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Area(
                        rs.getInt("id"),
                        rs.getString("descricao"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar área por descrição", e);
        }
    }

    /*
     * Busca uma área pelo ID.
     */
    public Area buscarPorId(int id) {
        String sql = "SELECT id, descricao FROM area WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Area(
                        rs.getInt("id"),
                        rs.getString("descricao"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar área por id", e);
        }
    }

    /*
     * Lista todas as áreas cadastradas.
     */
    public List<Area> listar() {
        List<Area> areas = new ArrayList<>();
        String sql = "SELECT id, descricao FROM area";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                areas.add(new Area(
                        rs.getInt("id"),
                        rs.getString("descricao")));
            }

            return areas;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar áreas", e);
        }
    }

    /*
     * Remove uma área pelo ID.
     */
    public void remover(int id) {
        String sql = "DELETE FROM area WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover área", e);
        }
    }
}