
package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Gota {
    private Texture dropImage;
    private Rectangle raindrop;

    public Gota() {
        // Carrega a imagem e define a posição inicial aleatória no topo
        dropImage = new Texture(Gdx.files.internal("assets/droplet.png"));
        raindrop = new Rectangle();
        raindrop.x = MathUtils.random(0, 800 - 64);
        raindrop.y = 480;
        raindrop.width = 64;
        raindrop.height = 64;
    }

    public void atualizar() {
        // Faz a gota cair
        raindrop.y -= 200 * Gdx.graphics.getDeltaTime();
    }

    public void desenhar(SpriteBatch batch) {
        batch.draw(dropImage, raindrop.x, raindrop.y);
    }

    public Rectangle getRetangulo() {
        return raindrop;
    }

    public boolean saiuDaTela() {
        return raindrop.y + 64 < 0;
    }

    public void dispose() {
        dropImage.dispose();
    }
}