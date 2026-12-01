package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Bubble extends GameObject implements idraw{
    private Vector2 bubbleVelocity;
	private Sound lifeSound;

    public Bubble(){
        imagem = new Texture(Gdx.files.internal("assets/bubble.png"));
		lifeSound = Gdx.audio.newSound(Gdx.files.internal("assets/life.wav"));
		rectangle = new Rectangle();
		rectangle.x = 800 / 2 - 64 / 2;
		rectangle.y = 480 - 64;
		rectangle.width = 20;
		rectangle.height = 20;
		bubbleVelocity = new Vector2(200, 100);
    }
    public void draw(SpriteBatch batch){
        batch.draw(imagem, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }
    
    public void setBVx(float bubbleVelocity) {
        this.bubbleVelocity.x = bubbleVelocity;
    }
    public void setBVy(float bubbleVelocity) {
        this.bubbleVelocity.y = bubbleVelocity;
    }
    @Override
    public void dispose() {
        super.dispose();
        lifeSound.dispose();
    }
    public void atualiza(Ship ship, int pontos, int vidas){
        rectangle.x += bubbleVelocity.x * Gdx.graphics.getDeltaTime();
			rectangle.y += bubbleVelocity.y * Gdx.graphics.getDeltaTime();
			// Testa a posição da bolha, se ela sair da tela, inverte a direção e
			// reposiciona a bolha
			if (rectangle.x < 0) {
				// bubbleVelocity.x = -bubbleVelocity.x;
				rectangle.x = 0;
			} else if (rectangle.x > 800) {
				// bubbleVelocity.x = -bubbleVelocity.x;
				rectangle.x = 0;
			}
			if (rectangle.y < 0) {
				// bubbleVelocity.y = -bubbleVelocity.y;
				rectangle.y = 480;
			} else if (rectangle.y > 480) {
				// bubbleVelocity.y = -bubbleVelocity.y;
				rectangle.y = 0;
			}

			if (rectangle.overlaps(ship.getRectangle())) {
				lifeSound.play();
				pontos++;
				if (pontos % 5 == 0) {
					vidas++;
				}

				rectangle.x = 800 / 2 - 64 / 2;
				rectangle.y = 480 - 64;
			}
    }
}
