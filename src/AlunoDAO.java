package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * AlunoDAO
 * Responsável por todas as operações de acesso a dados da entidade Aluno.
 * Aplica o padrão DAO utilizando JDBC.
 */
public class AlunoDAO {

    /*
     * Insere um novo aluno no banco de dados.
     */
    public void salvar(Aluno aluno) {
        String sql = "INSERT INTO aluno (ra) VALUES (?)";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getRa());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar aluno", e);
        }
    }

    /*
     * Verifica se um aluno já existe no banco pelo RA.
     */
    public boolean existe(String ra) {
        String sql = "SELECT 1 FROM aluno WHERE ra = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ra);
            ResultSet rs = stmt.executeQuery();

            return rs.next(); // true se encontrou, false caso contrário

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar existência do aluno", e);
        }
    }

    /*
     * Atualiza os dados do aluno.
     * (Atualmente o aluno possui apenas o RA, mas o método
     * já existe para evolução futura do sistema.)
     */
    public void atualizar(Aluno aluno) {
        String sql = "UPDATE aluno SET ra = ? WHERE ra = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getRa());
            stmt.setString(2, aluno.getRa());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar aluno", e);
        }
    }

    /*
     * Busca um aluno pelo RA.
     */
    public Aluno buscarPorRA(String ra) {
        String sql = "SELECT ra FROM aluno WHERE ra = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ra);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Aluno(rs.getString("ra"));
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar aluno", e);
        }
    }

    /*
     * Lista todos os alunos cadastrados.
     */
    public List<Aluno> listar() {
        String sql = "SELECT ra FROM aluno";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                alunos.add(new Aluno(rs.getString("ra")));
            }

            return alunos;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar alunos", e);
        }
    }

    /*
     * Remove um aluno pelo RA.
     */
    public void remover(String ra) {
        String sql = "DELETE FROM aluno WHERE ra = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ra);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover aluno", e);
        }
    }
}