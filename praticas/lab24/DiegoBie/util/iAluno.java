package util;

import java.rmi.RemoteException;

import servidor.Aluno;

public interface iAluno {
    public Aluno getAlunoPorId(int id) throws RemoteException;
}
