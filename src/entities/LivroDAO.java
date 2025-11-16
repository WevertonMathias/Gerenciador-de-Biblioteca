package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;

public class LivroDAO {
	
	private Connection conn;
	
	// Construtor que recebe a conexão da classe DB
	public LivroDAO(Connection conn) {
		this.conn = conn;
	}
	
	// 1. Inserir um livro
	public void insert(Livro livro) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement(
					"INSERT INTO Livros (titulo, autor,  ano_publicacao, disponivel) VALUES(?, ?, ?, ?)" ,
					 Statement.RETURN_GENERATED_KEYS
					 );
			st.setString(1, livro.getTitulo());
			st.setString(2, livro.getAutor());
			st.setInt(3, livro.getAnoPublicacao());
			st.setBoolean(4, livro.getDisponivel());
			
			int rowsAffected = st.executeUpdate();
			
			if(rowsAffected > 0) {
				ResultSet rs = st.getGeneratedKeys();
				if(rs.next()) {
					int id = rs.getInt(1);
					livro.setId(id);
				}
				DB.closeResultSet(rs);
			}
			else {
				throw new DbException("Erro: nenhuma linha foi inserida!");
			}
			
		}catch(SQLException e) {
				throw new DbException(e.getMessage());
			}
			finally{
				DB.closeStatement(st);
			}
			
		}

	// 2. Atualizar um livro
	public void update(Livro livro) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement("UPDATE livros SET titulo = ?, autor = ?, disponivel = ? WHERE id = ?"
					);
			st.setString(1, livro.getTitulo());
			st.setString(2, livro.getAutor());
			st.setBoolean(3, livro.getDisponivel());
			st.setInt(4, livro.getId());
			
			st.executeUpdate();
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
		}
	}
	
	// 3. Deletar um livro por id
	public void deleteDyId(Integer id) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement("DELETE FROM livros WHERE id = ?");
			st.setInt(1, id);
			int linhasAfetadas =st.executeUpdate();
			
			if(linhasAfetadas == 0) {
				throw new DbException("Nenhum livro encontrado com o ID informado." + id);
			}
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
		}
	}
	
	// 4. Buscar um livro por id
	public Livro buscarPorId(Integer idLivro) {
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = conn.prepareStatement("SELECT * FROM livros WHERE id = ?");
			st.setInt(1, idLivro);
			rs = st.executeQuery();
			
			if(rs.next()) {
				Livro livro = new Livro();
				livro.setId(rs.getInt("id"));
				livro.setTitulo(rs.getString("titulo"));
				livro.setAutor(rs.getString("autor"));
				livro.setDisponivel(rs.getBoolean("disponivel"));
				return livro;
			}
			return null;
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
			DB.closeResultSet(rs);
		}
	}
	
	// 5. Listar todos os livros
	public List<Livro> findAll(){
		Statement st = null;
		ResultSet rs = null;
		try {
			st = conn.createStatement();
			rs = st.executeQuery("SELECT * FROM livros");
			
			List<Livro> list = new ArrayList<Livro>();
			
			while(rs.next()) {
				Livro livro = instantiateLivro(rs);
				list.add(livro);
			}
			return list;
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(null);
			DB.closeResultSet(rs);
		}
	}
    
	// Método auxiliar para criar objetos Livro a partir do ResultSet
	private Livro instantiateLivro(ResultSet rs) throws SQLException {
		Livro livro = new Livro();
		livro.setId(rs.getInt("id"));
		livro.setTitulo(rs.getString("titulo"));
		livro.setAutor(rs.getNString("autor"));
		livro.setAnoPublicacao(rs.getInt("ano_publicacao"));
		livro.setDisponivel(rs.getBoolean("disponivel"));
		return livro;
	}
}
