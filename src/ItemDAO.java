package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

/*
 * ItemDAO
 * Responsável pela persistência dos itens de empréstimo.
 * Utilizado nos casos de uso Emprestar Livro e Devolver Livro.
 */
public class ItemDAO {

    /*
     * Salva um item no banco no momento do empréstimo.
     * O campo devolvido inicia como false e data_devolucao como NULL.
     */
    public void salvar(Item item, int idEmprestimo) {

        String sql = """
                INSERT INTO item
                (emprestimo_id, codigo_livro, data_devolucao, devolvido)
                VALUES (?, ?, NULL, false)
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEmprestimo);
            ps.setInt(2, item.getLivro().getCodigo());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar item de empréstimo", e);
        }
    }

    /*
     * Localiza um item de empréstimo ativo (não devolvido)
     * a partir do código do livro.
     */
    public Item buscarItemAtivoPorCodigoLivro(int codigoLivro) {

        String sql = """
                SELECT id, emprestimo_id, data_devolucao
                FROM item
                WHERE codigo_livro = ?
                  AND devolvido = false
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, codigoLivro);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setEmprestimoId(rs.getInt("emprestimo_id"));
                item.setDataDevolucao(rs.getDate("data_devolucao"));
                item.setDevolvido(false);
                return item;
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar item ativo", e);
        }
    }

    /*
     * Registra a devolução de um item.
     */
    public void registrarDevolucao(int idItem, Date dataDevolucao) {

        String sql = """
                UPDATE item
                SET data_devolucao = ?, devolvido = true
                WHERE id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(dataDevolucao.getTime()));
            ps.setInt(2, idItem);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar devolução do item", e);
        }
    }

    /*
     * Verifica se ainda existem itens pendentes (não devolvidos)
     * para um determinado empréstimo.
     */
    public boolean existeItemPendente(int idEmprestimo) {

        String sql = """
                SELECT COUNT(*)
                FROM item
                WHERE emprestimo_id = ?
                  AND devolvido = false
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEmprestimo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar itens pendentes", e);
        }
    }
}