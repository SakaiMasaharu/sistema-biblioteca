package src;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * TituloDAO
 * Responsável pelo acesso aos dados da entidade Titulo.
 * Aplica o padrão DAO utilizando JDBC.
 */
public class TituloDAO {

	/*
	 * Salva um novo título no banco de dados.
	 * O ID gerado é atribuído ao objeto Titulo.
	 */
	public void salvar(Titulo titulo) {
		String sql = "INSERT INTO titulo (nome, prazo) VALUES (?, ?) RETURNING id";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, titulo.getNome());
			ps.setInt(2, titulo.getPrazo());

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				titulo.setId(rs.getInt("id"));
			}

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao salvar título", e);
		}
	}

	/*
	 * Verifica se já existe um título com o nome informado.
	 */
	public boolean existePorNome(String nome) {
		String sql = "SELECT 1 FROM titulo WHERE nome = ?";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, nome);
			ResultSet rs = ps.executeQuery();
			return rs.next();

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao verificar título", e);
		}
	}

	/*
	 * Busca um título pelo nome.
	 */
	public Titulo buscarPorNome(String nome) {
		String sql = "SELECT id, nome, prazo FROM titulo WHERE nome = ?";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, nome);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return new Titulo(
						rs.getInt("id"),
						rs.getString("nome"),
						rs.getInt("prazo"));
			}

			return null;

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao buscar título por nome", e);
		}
	}

	/*
	 * Busca um título pelo ID.
	 */
	public Titulo buscarPorId(int id) {
		String sql = "SELECT id, nome, prazo FROM titulo WHERE id = ?";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return new Titulo(
						rs.getInt("id"),
						rs.getString("nome"),
						rs.getInt("prazo"));
			}

			return null;

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao buscar título por id", e);
		}
	}

	/*
	 * Lista todos os títulos cadastrados.
	 */
	public List<Titulo> listar() {
		List<Titulo> titulos = new ArrayList<>();
		String sql = "SELECT id, nome, prazo FROM titulo";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				titulos.add(new Titulo(
						rs.getInt("id"),
						rs.getString("nome"),
						rs.getInt("prazo")));
			}

			return titulos;

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao listar títulos", e);
		}
	}

	/*
	 * Remove um título pelo ID.
	 */
	public void remover(int id) {
		String sql = "DELETE FROM titulo WHERE id = ?";

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			ps.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao remover título", e);
		}
	}
}