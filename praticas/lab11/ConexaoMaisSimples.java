import java.io.FileOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class ConexaoMaisSimples{
	String nome[];
	String titulo[];
	int i=0;

	public boolean arquivoCSV(){
		int i=0;
		try {
			FileOutputStream out = new FileOutputStream("myfile.txt");
			PrintStream ps = new PrintStream(out);
			ps.print("Artista; Musica");
			while (nome[i]!=null) {
				ps.print(nome[i]+';'+titulo[i]+'\n');
				i++;
			}
			

			return true;
		} catch (Exception e) {
			return false;
		}
	}
	public ConexaoMaisSimples() {
		
		// Conexão com o driver JDBC
		String nomeJDBC = "jdbc:mysql://localhost/discdb";
		String configTimeZone = "?useTimezone=true&serverTimezone=UTC";
		String nomeUser = "root";
		String password = "";
		nome = new String[400];
		titulo = new String[400];

		try {
		
		//Class.forName("com.mysql.jdbc.Driver");
		Class.forName("com.mysql.cj.jdbc.Driver"); 

		Connection con = 
			DriverManager.getConnection(nomeJDBC+configTimeZone, nomeUser, password);

		// Acessa um banco de dados específico.
		Statement st = con.createStatement();
		st.executeUpdate("USE " + "discdb");

		// Faz a consulta SQL
		String pedido = "Select m.CodMus, m.Titulo, a.Nome from musica as m join faixa as f on f.CodMus = m.CodMus join disco as d on d.CodDisco = f.CodDisco join artista as a on a.CodArt = d.CodArt;";
		
		ResultSet rs = st.executeQuery(pedido);

		// Mostra os resultados da consulta
		int numeroLinhas = 1;

		while (rs.next()) {
			System.out.println("REGISTRO: " + numeroLinhas );

			System.out.print("Artista: ");
			nome[i]=rs.getString("Nome");
			System.out.println(nome[i]);
			
			
			System.out.print("Música: ");
			titulo[i]=rs.getString("Titulo");
			System.out.println(titulo[i]);			

			numeroLinhas++;
			i++;
		}
		
		/*	
		String sql = "Insert INTO Pensamentos(Texto, Autor) "
				+ "VALUES ('Penso, logo sei isso!', 'Eu');";		
		
		int linhasAlteradas = st.executeUpdate(sql);

		System.out.println(linhasAlteradas);
	 	*/
		st.close();
		con.close();
		} catch (ClassNotFoundException | SQLException  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally{
			
		}

		// public void gravarTXT(){
		// 	int i=0;
		// 	System.out.println("Artista; Música");
		// 	while(i<nome.length){
		// 		System.out.println(nome[i]+';'+titulo[i]);
		// 		i++;
		// 	}
		// }
		arquivoCSV();
	}
	
	public static void main(String[] args) {
		new ConexaoMaisSimples();

	}

}
