
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Pessoa {
	private int matricula;
	String nome, email;

	public Pessoa(int matricula, String nome, String email) {
		this.matricula = matricula;
		this.nome = nome;
		this.email = email;
	}

	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}

interface iPessoaDao {
	public List<Pessoa> getTodosPessoas();

	public Pessoa getPessoa(int matricula);
}

class PessoaDaoImp implements iPessoaDao {
	List<Pessoa> pessoal;

	public PessoaDaoImp(ResultSet rs) {
		try {
			pessoal = new ArrayList<Pessoa>();
			while (rs.next()) {
				Pessoa pessoa = new Pessoa(rs.getInt("matricula"), rs.getString("nome"), rs.getString("email"));
				pessoal.add(pessoa);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	@Override
	public List<Pessoa> getTodosPessoas() {
		return pessoal;

	}

	@Override
	public Pessoa getPessoa(int matricula) {
		for (Pessoa pessoa : pessoal) {
			if (pessoa.getMatricula() == matricula) {
				return pessoa;
			}
		}
		return null;
	}
}

class PatternDaoDemo {
	public static void main(String[] args) {
		ConexaoMaisSimples conexao = new ConexaoMaisSimples();
		ResultSet rs = conexao.getRs();
		iPessoaDao pessoa = new PessoaDaoImp(rs);
		List<Pessoa> pessoas = pessoa.getTodosPessoas();

		System.out.println("Aperte 1 para mostrar todos os registros\nAperte 2 para mostrar apenas um registro\n");
		Scanner sc = new Scanner(System.in);
		int escolha = sc.nextInt();
		switch (escolha) {
			case 1:
				int i = 1;
				System.out.println("Matricula, Nome, Email");
				System.out.println("==========================================");
				for (Pessoa cont : pessoas) {
					System.out.println(i + ": " + cont.getMatricula() + "; " + cont.getNome() + ";" + cont.getEmail());
					i++;
				}

				break;
			case 2:
				System.out.println("Digite a matricula: ");
				int matricula = sc.nextInt();

				for (Pessoa cont : pessoas) {
					if (cont.getMatricula() == matricula) {
						System.out.println("Matricula, Nome, Email");
						System.out.println("==========================================");
						System.out.println(cont.getMatricula() + "; " + cont.getNome() + ";" + cont.getEmail());
					}
				}
				break;
			default:
				System.out.println("Escolha inválida");
				break;
		}
	}
}

public class ConexaoMaisSimples {
	private ResultSet rs;

	public ConexaoMaisSimples() {

		// Conexão com o driver JDBC
		String nomeJDBC = "jdbc:mysql://localhost/";
		String nomeUser = "root";
		String password = "";
		try {

			Class.forName("com.mysql.jdbc.Driver");

			Connection con = DriverManager.getConnection(nomeJDBC, nomeUser, password);

			// Acessa um banco de dados específico.
			Statement st = con.createStatement();
			st.executeUpdate("USE " + "bd_pessoal");

			// Faz a consulta SQL
			String pedido = "Select * From pessoal;";

			rs = st.executeQuery(pedido);

			// // Mostra os resultados da consulta
			// int numeroLinhas = 1;
			// System.out.print("REGISTRO;");
			// System.out.print("Nome;");
			// System.out.println("Email;");
			// while (rs.next()) {
			// System.out.print(numeroLinhas + ";");
			// System.out.print(rs.getString("nome") + ";");
			// System.out.println(rs.getString("email"));
			// numeroLinhas++;
			// }2

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		} finally {

		}

	}

	public ResultSet getRs() {
		return rs;
	}

	public void setRs(ResultSet rs) {
		this.rs = rs;
	}

	public static void main(String[] args) {
		new ConexaoMaisSimples();
	}

}
