package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import model.model;
import view.view;

public class controller implements ActionListener{
    public int indiceEstudante;
	Vector<String> estudantes;
    model modelo;
    view visao;
    public controller(){
        modelo = new model();
        indiceEstudante = 0;
        estudantes = modelo.carregaDados();
        visao = new view();
        adicionarEscutadores();
    }
    public void carregaDadosNaJanela() {		
		String linha = estudantes.get(indiceEstudante);
		String [] tokens = linha.split(";",-1);	
		visao.txtNome.setText(tokens[0]);
		visao.txtMatricula.setText(tokens[1]);
		visao.txtSerie.setText(tokens[2]);
		visao.txtCurso.setText(tokens[3]);
		visao.setTitle(indiceEstudante + 1 + " - " +  tokens[1]);
		testaLimites();
	}
   
    public void adicionarEscutadores(){
        visao.btnAnterior.addActionListener(this);
        visao.btnProximo.addActionListener(this);
    }
    
    private void testaLimites() {
				
		if(indiceEstudante == 0){
			visao.btnAnterior.setEnabled(false);
			visao.btnProximo.setEnabled(true);
			
		}else if(indiceEstudante  == estudantes.size()-1) {		
			visao.btnAnterior.setEnabled(true);
			visao.btnProximo.setEnabled(false);		
		}else {
			visao.btnAnterior.setEnabled(true);
			visao.btnProximo.setEnabled(true);
		}
		
	}
   
    @Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals(visao.btnProximo.getActionCommand()) ) {
			indiceEstudante++;
		}else {
			indiceEstudante--;
		}
		carregaDadosNaJanela();	
	}

    public static void main(String[] args) {
        new controller();
    }
}
