package application;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import db.DB;
import db.DbException;
import entities.Emprestimo;
import entities.EmprestimoDAO;
import entities.Livro;
import entities.LivroDAO;
import entities.Usuario;
import entities.UsuarioDAO;

public class Program {

	public static void main(String[] args) throws SQLException {
		Scanner sc = new  Scanner(System.in);
		
	    Connection conn = DB.getConnection();
		LivroDAO livroDao = new LivroDAO(conn);
		UsuarioDAO usuarioDao = new UsuarioDAO(conn);
		EmprestimoDAO emprestimoDao = new EmprestimoDAO(conn);
		
		int opcao = -1;
		while(opcao != 0) {
			System.out.println("\n===== MENU BIBLIOTECA =====");
			System.out.println("1 - Cadastrar livro");
			System.out.println("2 - Listar livros");
			System.out.println("3 - Cadastrar usuário");
			System.out.println("4 - Listar usuários");
			System.out.println("5 - Registrar empréstimo");
			System.out.println("6 - Listar empréstimos");
			System.out.println("7 - Devolver livro");
			System.out.println("0 - Sair");
			System.out.print("Opcao: ");
			opcao = sc.nextInt();
			sc.nextLine(); // limpa o buffer
			
			try {
				switch(opcao) {
				case 1:
					System.out.println("\n--- Novo livro ---");
					System.out.print("Titulo: ");
					String titulo = sc.nextLine();
					
					System.out.print("Autor: ");
					String autor = sc.nextLine();
					
					System.out.print("Ano de publicação: ");
					int ano = sc.nextInt();
					
					System.out.print("Disponivel: ");
					boolean disp =  sc.nextBoolean();
					
					Livro novo = new Livro(null, titulo, autor, ano, disp);
					
					livroDao.insert(novo);
					System.out.println("Livro cadastrado com Id: " + novo.getId());
					break;
					
				case 2:
					System.out.println("\n--- Listar livros ---");
					List<Livro> lista = livroDao.findAll();
					
					for(Livro livro: lista) {
						System.out.println(livro);
					}
					break;
					
				case 3:
					System.out.println("\n--- Cadastrar usuário ---");
					System.out.print("Nome do usuário: ");
					String nome = sc.nextLine();
					
					System.out.println("Telefone");
					String telefone = sc.nextLine();
					
					Usuario usuario = new Usuario(null, nome, telefone);
					
					usuarioDao.inserir(usuario);
					System.out.println("Usuário cadastrado!");
					break;
					
				case 4:
					System.out.println("\n--- Listar usuário ---");
					List<Usuario> usuarios = usuarioDao.listarTodos();
					
					for(Usuario usu: usuarios) {
						System.out.println(usu);
					}
					break;
					
				case 5:
					System.out.println("\n--- Registrar emprestimo ---");
					System.out.print("ID do livro: ");
					int idLivro = sc.nextInt();
					
					Livro livroEmp = livroDao.buscarPorId(idLivro);
					
					if(livroEmp == null) {
						System.out.println("Livro não encontrado.");
						break;
					}
					if(!livroEmp.getDisponivel()) {
						System.out.println("Livro já esta emprestado!");
						break;
					}
					
					System.out.print("ID do usuário: ");
					int idUsuario = sc.nextInt();
					
					Usuario userEmp = usuarioDao.buscarPorId(idUsuario);
					
					if(userEmp == null) {
						System.out.println("Usuário não encontrado!");
						break;
					}
					
					// cria empréstimo
					Emprestimo emp = new Emprestimo(
							null,
							idLivro,
							idUsuario,
							LocalDate.now(),
							LocalDate.now().plusDays(7)
							);
					emprestimoDao.insert(emp);
					
					// atualiza dispnibilidade do livro.
					livroEmp.setDisponivel(false);
					livroDao.update(livroEmp);
					
					System.out.println("Emprestimo registrado com sucesso");
					break;
					
				case 6:
					System.out.println("\n--- Listar empréstimos ---");
					List<Emprestimo> emps =  emprestimoDao.listarTodos();
					for(Emprestimo e: emps) {
						System.out.println(e);
					}
					break;
					
				case 7:
					System.out.println("\n--- Devolver livro ---");
					System.out.print("Digite o id do emprestimo: ");
					int id = sc.nextInt();
					
					Emprestimo e = emprestimoDao.buscarPorId(id);
					if(e == null) {
						System.out.println("Empréstimo não encontrado.");
						break;
					}
					
					// atualiza livro para disponivel.
					Livro livroDev = livroDao.buscarPorId(e.getIdLivro());
					livroDev.setDisponivel(true);
					livroDao.update(livroDev);
					emprestimoDao.deletar(id);
					System.out.println("Livro devolvido!");
					break;
					
				case 0:
					System.out.println("Encerrando o sistema...");
					break;
					
					default:
						System.out.println("Opção invalida!");
								
				}
			}catch(DbException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}
		sc.close();
		DB.closeConnection();
	}
}
