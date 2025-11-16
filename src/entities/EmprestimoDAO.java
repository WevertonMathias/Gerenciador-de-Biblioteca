package entities;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;

public class EmprestimoDAO {
	private Connection conn;
	
	public EmprestimoDAO(Connection conn) {
		this.conn = conn;
	}
	
	public void insert(Emprestimo e) throws SQLException{
		String sql = "INSERT INTO emprestimos (id_livro, id_usuario, data_emprestimo, data_devolucao) VALUES(?, ?, ?, ?)";
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, e.getIdLivro());
		stmt.setInt(2, e.getIdUsuario());
		stmt.setDate(3, Date.valueOf(e.getDataEmprestimo()));
		stmt.setDate(4, Date.valueOf(e.getDataDevolucao()));
		stmt.executeUpdate();
		stmt.close();
	}
	
	public Emprestimo buscarPorId(int id) throws SQLException{
		String sql = "SELECT * FROM emprestimos WHERE id = ?";
		PreparedStatement stmt = conn.prepareStatement(sql);
		stmt.setInt(1, id);
		
		ResultSet rs = stmt.executeQuery();
		Emprestimo e = null;
		
		while(rs.next()) {
			e = new Emprestimo(
					rs.getInt("id"),
			        rs.getInt("id_livro"),
			        rs.getInt("id_usuario"),
			        rs.getDate("data_emprestimo").toLocalDate(),
			        rs.getDate("data_devolucao").toLocalDate()
			        );
					
		}
		rs.close();
		stmt.close();
		return e;
	}
	
	public List<Emprestimo> listarTodos() throws SQLException{
		String sql = "SELECT * FROM emprestimos";
		PreparedStatement stmt = conn.prepareStatement(sql);
		ResultSet rs = stmt.executeQuery();
		
		List<Emprestimo> lista = new ArrayList<>();
		while(rs.next()) {
			Emprestimo e = new Emprestimo();
					e.setId(rs.getInt("id"));
					e.setIdLivro(rs.getInt("id_livro"));
					e.setIdUsuario(rs.getInt("id_usuario"));
					e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
					e.setDataDevolucao(rs.getDate("data_devolucao").toLocalDate());
					lista.add(e);
		}
		return lista;
	}
	
	public boolean atualizar(Emprestimo emp) {
		PreparedStatement st = null;
		try {
				st = conn.prepareStatement("UPDATE emprestimos SET id_livo=?, id_usuario=?, data__emprestimo=?, data_devolucao=?");
				st.setInt(1, emp.getIdLivro());
				st.setInt(2, emp.getIdUsuario());
				st.setDate(3, java.sql.Date.valueOf(emp.getDataEmprestimo()));
				if(emp.getDataDevolucao() != null) {
					st.setDate(4, java.sql.Date.valueOf(emp.getDataDevolucao()));
				}else {
					st.setNull(4, java.sql.Types.DATE);
				}
				st.setInt(5, emp.getId());
				
				int linhas = st.executeUpdate();
				return linhas > 0;
		}catch(SQLException e) {
			System.out.println("Erro ao atualizar empréstio: " + e.getMessage());
			return false;
		}
		
		
	}
	
	public void deletar(int id){
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement("DELETE FROM emprestimos WHERE id = ?");
			st.setInt(1, id);
			int linhasAfetada = st.executeUpdate();
			
			if(linhasAfetada == 0) {
				System.out.println("Nenhum empréstimo encontrado com esse ID.");
			}else {
				System.out.println("Empréstimo removido com sucesso.");
			}
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
		}
        }
}
