package com.gpjecc.blogspot.chuvagame;

//import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
//import com.badlogic.gdx.audio.Music;
//import com.badlogic.gdx.audio.Sound;
//import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
//import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
//import com.badlogic.gdx.utils.Array;
//import com.badlogic.gdx.utils.TimeUtils;


public class Balde {

    private Texture bucketImage;
    private Rectangle bucket; 

    public Balde() {
        bucketImage = new Texture(Gdx.files.internal("assets/bucket.png"));
        bucket = new Rectangle();
        bucket.x = 800 / 2 - 64 / 2; 
        bucket.y = 20; 
        bucket.width = 64;
        bucket.height = 64;
    }
    
    public void atualizar(OrthographicCamera camera) {
        if (Gdx.input.isTouched()) {
            Vector3 touchPos = new Vector3();
            touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            bucket.x = touchPos.x - 64 / 2;
        }
        if (Gdx.input.isKeyPressed(Keys.LEFT)) bucket.x -= 200 * Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Keys.RIGHT)) bucket.x += 200 * Gdx.graphics.getDeltaTime();

        if (bucket.x < 0) bucket.x = 0;
        if (bucket.x > 800 - 64) bucket.x = 800 - 64;
    }

    public void desenhar(SpriteBatch batch) {
        batch.draw(bucketImage, bucket.x, bucket.y);
    }

    public Rectangle getRetangulo() {
        return bucket;
    }

    public void dispose() {
        bucketImage.dispose();
    }
}

