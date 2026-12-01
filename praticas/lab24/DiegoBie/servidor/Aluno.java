package servidor;

import java.rmi.RemoteException;

public class Aluno implements java.io.Serializable{

    private int id;
    private String nome,email, turma;
    private char genero;
    public Aluno(int id, String nome, String email, String turma, char genero) throws RemoteException{
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.turma = turma;
        this.genero = genero;
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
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
    public String getTurma() {
        return turma;
    }
    public void setTurma(String turma) {
        this.turma = turma;
    }
    public char getGenero() {
        return genero;
    }
    public void setGenero(char genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return + id + "," + nome + "," + email + "," + turma + "," + genero;
    }

}
