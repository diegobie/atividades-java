package com.gpjecc.blogspot.chuvagame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class Ship extends GameObject implements idraw{
    private Sound explosionSound;

    public Ship() {
        //super(imagem, rectangle);
        imagem = new Texture(Gdx.files.internal("assets/ship.png"));
        this.rectangle = new Rectangle();
        rectangle.x = 800 / 2 - 64 / 2; // centraliza o player horizontalmente
		rectangle.y = 100; // o canto inferior esquerdo do player fica 20 pixels acima da borda inferior da
								// tela
		rectangle.width = imagem.getWidth();
		rectangle.height = imagem.getHeight();
        
        explosionSound = Gdx.audio.newSound(Gdx.files.internal("assets/explosion.wav"));

    }
    public void draw(SpriteBatch batch){
        batch.draw(imagem, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }
    @Override
    public void dispose() {
        super.dispose();
        explosionSound.dispose();
    }
    public void playSound(){
        explosionSound.play();
    }

    public void atualizaShip(OrthographicCamera camera){
        // processa a entrada do usuário
		if (Gdx.input.isTouched()) {
			Vector3 touchPos = new Vector3();
			touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
			camera.unproject(touchPos);
			rectangle.x = touchPos.x - rectangle.width / 2;
			rectangle.y = touchPos.y - rectangle.height / 2;
		}

		if (Gdx.input.isKeyPressed(Keys.LEFT))
			rectangle.x -= 200 * Gdx.graphics.getDeltaTime();
		if (Gdx.input.isKeyPressed(Keys.RIGHT))
			rectangle.x += 200 * Gdx.graphics.getDeltaTime();
		if (Gdx.input.isKeyPressed(Keys.UP))
			rectangle.y += 200 * Gdx.graphics.getDeltaTime();
		if (Gdx.input.isKeyPressed(Keys.DOWN))	
			rectangle.y -= 200 * Gdx.graphics.getDeltaTime();


		// garante que o player fique dentro dos limites da tela
		if (rectangle.x < 0)
			rectangle.x = 0;
		if (rectangle.x > 800 - rectangle.width)
			rectangle.x = 800 - rectangle.width;
		if (rectangle.y < 0)
			rectangle.y = 0;
		if (rectangle.y > 480 - rectangle.height)
			rectangle.y = 480 - rectangle.height;
    }

}
