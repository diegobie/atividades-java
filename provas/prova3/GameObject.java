package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class GameObject{
    protected Texture imagem;
    protected Rectangle rectangle;

    public GameObject(Texture imagem, Rectangle rectangle){
        this.imagem = imagem;
        this.rectangle = rectangle;
    }
    public GameObject(){

    }
    public void dispose(){
        imagem.dispose();
    }
    public Texture getImagem() {
        return imagem;
    }
    public void setImagem(Texture imagem) {
        this.imagem = imagem;
    }
    public Rectangle getRectangle() {
        return rectangle;
    }
    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }
    
}
