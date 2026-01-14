package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

/*
 * EmprestimoDAO
 * Responsável pelo acesso aos dados da entidade Emprestimo.
 * Implementa o padrão DAO utilizando JDBC.
 */
public class EmprestimoDAO {

    /*
     * Salva um novo empréstimo no banco de dados.
     * O empréstimo inicia como NÃO finalizado.
     * O ID gerado pelo banco é atribuído à entidade.
     */
    public void salvar(Emprestimo emprestimo, String raAluno) {

        String sql = """
                    INSERT INTO emprestimo (ra_aluno, data_emprestimo, data_prevista, finalizado)
                    VALUES (?, ?, ?, false)
                    RETURNING id
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, raAluno);
            ps.setDate(2, new java.sql.Date(emprestimo.getDataEmprestimo().getTime()));
            ps.setDate(3, new java.sql.Date(emprestimo.getDataPrevista().getTime()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                emprestimo.setId(rs.getInt("id"));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar empréstimo", e);
        }
    }

    /*
     * Busca um empréstimo pelo ID.
     * Usado principalmente no caso de uso Devolver Livro.
     */
    public Emprestimo buscarPorId(int id) {

        String sql = """
                    SELECT id, ra_aluno, data_emprestimo, data_prevista, finalizado
                    FROM emprestimo
                    WHERE id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Emprestimo emprestimo = new Emprestimo();
                emprestimo.setId(rs.getInt("id"));
                emprestimo.setRaAluno(rs.getString("ra_aluno"));
                emprestimo.setDataEmprestimo(rs.getDate("data_emprestimo"));
                emprestimo.setDataPrevista(rs.getDate("data_prevista"));
                emprestimo.setFinalizado(rs.getBoolean("finalizado"));
                return emprestimo;
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar empréstimo", e);
        }
    }

    /*
     * Marca um empréstimo como finalizado.
     * Executado quando todos os itens foram devolvidos.
     */
    public void finalizarEmprestimo(int idEmprestimo) {

        String sql = """
                    UPDATE emprestimo
                    SET finalizado = true
                    WHERE id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEmprestimo);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao finalizar empréstimo", e);
        }
    }

    /*
     * Atualiza a data prevista de devolução do empréstimo.
     * Pode ser usada caso alguma regra de negócio exija ajuste posterior.
     */
    public void atualizarDataPrevista(int idEmprestimo, Date novaData) {

        String sql = """
                    UPDATE emprestimo
                    SET data_prevista = ?
                    WHERE id = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(novaData.getTime()));
            ps.setInt(2, idEmprestimo);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar data prevista", e);
        }
    }
}