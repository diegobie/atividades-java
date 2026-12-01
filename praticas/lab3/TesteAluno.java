import java.util.Scanner;

class Aluno{
	int matricula;
	String nome="";
	int grupo;
	int subturma;
	String senha="";
	
	public Aluno(int matricula_, String nome_, int grupo_, int subturma_, String senha_){
		matricula=matricula_;
		nome=nome_;
		grupo=grupo_;
		subturma=subturma_;
		if(senha_.length()<=6){
			if(senha_.length()>=3){
				senha=senha_;
			}
		}else{
			senha = "Erro";
		}
	}
	public String ImprimeAluno(){
		String senhaNova="";
		for(int i=0; i<senha.length(); i++){
			senhaNova +="*";
		}
		return "Aluno [matricula=" + matricula+ ", nome=" + nome +", grupo=" + grupo+", subturma="+subturma+", senha="+senhaNova+"]";
	}
}
public class TesteAluno{
	
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		Aluno[] listaAlunos=new Aluno[3];
		for(int i=0; i<3; i++){
			
			System.out.println("Digite a matricula:");
			int matricula=ler.nextInt();
			ler.nextLine();
			System.out.println("Digite o nome:");
			String nome=ler.nextLine();
			System.out.println("Digite o grupo:");
			int grupo=ler.nextInt();
			System.out.println("Digite a subturma:");
			int subturma=ler.nextInt();
			System.out.println("Digite a senha:");
			String senha=ler.next();
			
			listaAlunos[i]=new Aluno(matricula, nome, grupo, subturma, senha);
		}
		
	
		System.out.println("ALunos:");
		for(int i=0; i<listaAlunos.length; i++){
			System.out.println(listaAlunos[i].ImprimeAluno());
		}
	}
}

	
	

	