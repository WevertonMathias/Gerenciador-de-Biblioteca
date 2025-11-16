package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;

public class UsuarioDAO {
	private Connection conn;
	
	public UsuarioDAO(Connection conn) {
		this.conn = conn;
	}
	
	public void inserir(Usuario usuario) {
		PreparedStatement st = null;
		
		try {
			st = conn.prepareStatement(
					"INSERT INTO usuarios (nome, telefone) VALUES (?, ?)");
			st.setString(1, usuario.getNome());
			st.setString(2, usuario.getTelefone());
			
			st.executeUpdate();
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);;
		}
	}
	
	public Usuario buscarPorId(int id) {
		PreparedStatement  st = null;
		ResultSet rs = null;
		
		try {
			st = conn.prepareStatement("SELECT * FROM usuarios WHERE id=?");
			
			st.setInt(1, id);
			rs = st.executeQuery();
			
			if(rs.next()) {
				Usuario obj = new Usuario();
				obj.setId(rs.getInt("id"));
				obj.setNome(rs.getString("nome"));
				obj.setTelefone(rs.getString("telefone"));
				return obj;
			}
			return null;
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
			DB.closeResultSet(rs);
		}
	}
	
	public List<Usuario> listarTodos(){
		List<Usuario> lista = new ArrayList<>();
		PreparedStatement st = null;
		ResultSet  rs = null;
		
		try {
			st = conn.prepareStatement("SELECT * FROM usuarios ORDER BY nome");
			rs = st.executeQuery();
			
			while(rs.next()) {
				Usuario obj = new Usuario();
				obj.setId(rs.getInt("id"));
				obj.setNome(rs.getString("nome"));
				obj.setTelefone(rs.getString("telefone"));
				lista.add(obj);
			}
			return lista;
		}catch(SQLException e) {
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
			DB.closeResultSet(rs);
		}
	}
	public void deletar(int id) {
		PreparedStatement st = null;
		
		try {
			st = conn.prepareStatement("DELETE FROM usuarios WHERE id=?");
			st.setInt(1, id);
			st.executeUpdate();
		}catch(SQLException e){
			throw new DbException(e.getMessage());
		}finally {
			DB.closeStatement(st);
		}
		
	}

}
