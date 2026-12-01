package com.gpjecc.blogspot.chuvagame;

import java.util.Iterator;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

public class SimpleGame extends ApplicationAdapter {
  
   //private Texture dropImage;
   
   private Sound dropSound;
   private Music rainMusic;
   private SpriteBatch batch;
   private OrthographicCamera camera;
   // private Rectangle bucket;   
   // private Array<Rectangle> raindrops;
   
   // private long lastDropTime;
   private Balde bucket;
   private Array<Gota> raindrops;
   private long lastDropTime;

   @Override
   public void create() {
      // load the images for the droplet and the bucket, 64x64 pixels each
      //dropImage = new Texture(Gdx.files.internal("assets/droplet.png"));
      

      // load the drop sound effect and the rain background "music"
      dropSound = Gdx.audio.newSound(Gdx.files.internal("assets/drop.wav"));
      rainMusic = Gdx.audio.newMusic(Gdx.files.internal("assets/rain.mp3"));

      // start the playback of the background music immediately
      rainMusic.setLooping(true);
      rainMusic.play();

      // create the camera and the SpriteBatch
      camera = new OrthographicCamera();
      camera.setToOrtho(false, 800, 480);
      batch = new SpriteBatch();

      // create a Rectangle to logically represent the bucket
      bucket = new Balde();
      
      // create the raindrops array and spawn the first raindrop
      raindrops = new Array<>();
      spawnRaindrop();
   }

    private void spawnRaindrop() {
       Gota gota = new Gota();
       raindrops.add(gota);
       lastDropTime = TimeUtils.nanoTime();
    }

   @Override
   public void render() {
      // clear the screen with a dark blue color. The
      // arguments to glClearColor are the red, green
      // blue and alpha component in the range [0,1]
      // of the color to be used to clear the screen.
      Gdx.gl.glClearColor(0, 0, 0.2f, 1);
      Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

      // tell the camera to update its matrices.
      camera.update();

      // tell the SpriteBatch to render in the
      // coordinate system specified by the camera.
      batch.setProjectionMatrix(camera.combined);

      // begin a new batch and draw the bucket and
      // all drops
      batch.begin();
      bucket.desenhar(batch);
      for(Gota gota:raindrops) {
         //batch.draw(dropImage, raindrop.x, raindrop.y);
      gota.desenhar(batch);
      }
      batch.end();

      bucket.atualizar(camera);
   

      // check if we need to create a new raindrop
      if(TimeUtils.nanoTime() - lastDropTime > 1000000000) spawnRaindrop();

      // move the raindrops, remove any that are beneath the bottom edge of
      // the screen or that hit the bucket. In the later case we play back
      // a sound effect as well.
      Iterator<Gota> iter = raindrops.iterator();      
      while(iter.hasNext()) {
         Gota gota = iter.next();         
         gota.atualizar();
         if(gota.saiuDaTela()){
            gota.dispose();
            iter.remove();
         }
         else if(gota.getRetangulo().overlaps(bucket.getRetangulo()))   {
            dropSound.play();
            gota.dispose();
            iter.remove();
         }
      }
   }

   @Override
   public void dispose() {
      // dispose of all the native resources
      bucket.dispose();
      for(Gota gota: raindrops){
         gota.dispose();
      } 
      dropSound.dispose();
      rainMusic.dispose();
      batch.dispose();
   }
}

