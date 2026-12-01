package util;

import java.io.Serializable;

public class Carro implements Serializable{

    private int id;
    private String modelo,cambio;
    private int ano;
    private float quilometragem;
    public Carro(int id, String modelo,  int ano, float quilometragem,String cambio) {
        this.id = id;
        this.modelo = modelo;
        this.cambio = cambio;
        this.ano = ano;
        this.quilometragem = quilometragem;
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCambio() {
        return cambio;
    }

    public void setCambio(String cambio) {
        this.cambio = cambio;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public float getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(float quilometragem) {
        this.quilometragem = quilometragem;
    }

    @Override
    public String toString() {
        return + id + "," + modelo + "," + ano + "," + quilometragem + "," + cambio;
    }

}
