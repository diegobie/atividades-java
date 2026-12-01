package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;

public class model {
    public Vector<String> carregaDados() {
		Vector<String> lista = new Vector<>();
		try {
			Scanner leitor = new Scanner(new File("estudantes.csv"));			
			leitor.nextLine(); //Remove cabeçalho.					
			
			while (leitor.hasNextLine()) {
				lista.add(leitor.nextLine());			
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println(e.getMessage());
		}
		return lista;
	}
}
