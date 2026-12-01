package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

public class Enemy extends GameObject implements idraw{
    public Enemy(){
        imagem = new Texture(Gdx.files.internal("assets/enemy.png"));
        rectangle = new Rectangle();
		rectangle.x = MathUtils.random(0, 800 - 64);
		rectangle.y = 480;
		rectangle.width = imagem.getWidth();
		rectangle.height = imagem.getHeight();
    }
    public static void spawnShip( Array<Enemy> enemyRectangles){
        Enemy enemy = new Enemy();
		enemyRectangles.add(enemy);


    }
    @Override
    public void draw(SpriteBatch batch) {
        
    }
    @Override
    public void dispose() {
        super.dispose();
    }
    public void setRectY(float valor){
        rectangle.y = valor;
    }
    public float getRectY(){
        return rectangle.y;
    }
}
