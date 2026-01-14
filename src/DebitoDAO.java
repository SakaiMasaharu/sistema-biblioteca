package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/*
 * DebitoDAO
 * Responsável pela persistência de débitos de alunos.
 */
public class DebitoDAO {

    /*
     * Salva um débito no banco de dados
     */
    public void salvar(Debito debito) {

        String sql = """
                INSERT INTO debito (ra_aluno, valor)
                VALUES (?, ?)
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, debito.getRaAluno());
            ps.setDouble(2, debito.getValor());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar débito", e);
        }
    }

    public boolean existeDebitoParaAluno(String raAluno) {

        String sql = """
                    SELECT COUNT(*)
                    FROM debito
                    WHERE ra_aluno = ?
                """;

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, raAluno);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar débito do aluno", e);
        }
    }

}