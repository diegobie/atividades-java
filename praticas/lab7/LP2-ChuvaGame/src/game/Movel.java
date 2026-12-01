package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Movel {
    protected transient Texture image;
    protected transient Sound sound;
    protected Rectangle rectangle;
    int velocidadeX = 200;
    int velocidadeY = 200;
    public Movel(){

    }

    public Movel(String imagePath, String soundPath, Rectangle rectangle) {
        if (image == null) {
            image = new Texture(imagePath);
        }   
        if (sound == null) {
            sound =  Gdx.audio.newSound(Gdx.files.internal(soundPath));
        }        
        this.rectangle = rectangle;
    }
  
    
       public Movel( Texture image, Sound sound, Rectangle rectangle) {
        this.image = image;
        this.sound = sound;
        this.rectangle = rectangle;
    }

    public void draw(SpriteBatch batch) {
        if(image != null) {
            batch.draw(image, rectangle.x, rectangle.y);
        }        
    } 


    public void moveX(float deltaTime) {
        //MRU - Df = Di + V * t
        this.rectangle.x = this.rectangle.x + velocidadeX * deltaTime;        
    }       

    public void moveY(float deltaTime) {
        //MRU - Df = Di + V * t
        this.rectangle.y = this.rectangle.y + velocidadeY * deltaTime;        
    }       

    public void dispose() {
        if (image != null) {
            image.dispose();
            image = null;
        }
        if (sound != null) {
            sound.dispose();
            sound = null;
        }
    }

    public void playSound() {
        if (sound != null) {
            sound.play();
        }
    }

    public Texture getImage() {
        return image;
    }
    public  void setImage(Texture image) {
        this.image = image;
    }
    public  Sound getSound() {
        return sound;
    }
    public  void setSound(Sound sound) {
        this.sound = sound;
    }
    public Rectangle getRectangle() {
        return rectangle;
    }
    public void setRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }    
    
    public boolean colidiuCom(Movel outro) {
        return this.rectangle.overlaps(outro.getRectangle());
    }
        
}
